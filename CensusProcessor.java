package wk16;
import java.util.*;


/**
 * Write a description of class CensusProcessor here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class CensusProcessor
{
    // SECTION B : CSV Parsing
    public static Student[] parseCSV(String[] csvData)
    {
        Student[] students = new Student[csvData.length - 1];

        for(int i = 1; i < csvData.length; i++)
        {
            String[] parts = csvData[i].split(",");

            String name = parts[0].trim();
            int age = Integer.parseInt(parts[1].trim());
            String school = parts[2].trim();
            int grade = Integer.parseInt(parts[3].trim());
            String citizenship = parts[4].trim();
            String phone = parts[5].trim();

            students[i - 1] = new Student(name, age, school, grade, citizenship, phone);
        }

        return students;
    }

    // SECTION C : Citizenship Validation
    public static boolean isValidCitizenship(String cit)
    {
        if(cit.length() != 10)
            return false;

        if(cit.charAt(2) != '-')
            return false;

        for(int i = 0; i < cit.length(); i++)
        {
            if(i == 2)
                continue;

            if(!Character.isDigit(cit.charAt(i)))
                return false;
        }
        return true;
    }

    // SECTION D : findBySchool
    public static Student[] findBySchool(Student[] students, String school)
    {
        ArrayList<Student> list = new ArrayList<>();

        for(Student s : students)
        {
            if(s.getSchool().equalsIgnoreCase(school))
                list.add(s);
        }

        return list.toArray(new Student[0]);
    }

    // countByGrade
    public static int countByGrade(Student[] students, int grade)
    {
        int count = 0;

        for(Student s : students)
        {
            if(s.getGrade() == grade)
                count++;
        }
        return count;
    }

    // averageAge
    public static double averageAge(Student[] students)
    {
        int total = 0;

        for(Student s : students)
        {
            total += s.getAge();
        }
        return (double) total / students.length;
    }

    // findLongestName
    public static Student findLongestName(Student[] students)
    {
        Student longest = students[0];

        for(Student s : students)
        {
            if(s.getName().length() > longest.getName().length())
                longest = s;
        }
        return longest;
    }

    // SECTION E : Census Report
    public static String generateCensusReport(Student[] students)
    {
        StringBuilder sb = new StringBuilder();

        int valid = 0;
        int invalid = 0;

        for(Student s : students)
        {
            if(isValidCitizenship(s.getCitizenship()))
                valid++;
            else
                invalid++;
        }

        sb.append("===== Nepal School Census Report =====\n\n");
        sb.append("Total students: " + students.length +
                  "     Valid records: " + valid +
                  "     Invalid: " + invalid + "\n\n");

        sb.append("-- Student List --\n\n");

        for(Student s : students)
        {
            String status = isValidCitizenship(s.getCitizenship()) ? "VALID" : "INVALID";

            sb.append(String.format("%-6s %-22s | %2d | Grade %2d | %s\n",
                    s.getNameInitials(),
                    s.getName(),
                    s.getAge(),
                    s.getGrade(),
                    status));
        }

        sb.append("\nStatistics:\n");
        sb.append("Average age: " +
                String.format("%.1f", averageAge(students)) + "\n");

        Student longest = findLongestName(students);

        sb.append("Longest name: " +
                longest.getName() +
                " (" + longest.getName().length() + " chars)\n\n");

        sb.append("Students per School:\n");

        HashMap<String,Integer> map = new HashMap<>();

        for(Student s : students)
        {
            map.put(s.getSchool(),
                    map.getOrDefault(s.getSchool(),0) + 1);
        }

        for(String school : map.keySet())
        {
            sb.append(school + ": " + map.get(school) + " students\n");
        }

        return sb.toString();
    }

    // MAIN METHOD
    public static void main(String[] args)
    {
        String[] csvData = {
            "Name,Age,School,Grade,Citizenship,Phone",
            "Ram Bahadur Thapa,18,Itahari Int. College,12,01-0012345,9841234567",
            "Sita Kumari Rai,17,Itahari Int. College,11,01-0054321,9807654321",
            "Hari Prasad Sharma,19,ICK College,12,02-0098765,9812345678",
            "Gita Devi Tamang,16,ICP College,10,03-0011111,9800000000",
            "Bikash Kumar Limbu,18,Itahari Int. College,12,01-0077777,9841111111",
            "Anita Rai,17,ICK College,11,04-002222,981234",
            "Deepak Shah,20,ICP College,12,01-00ABCDE,9867890123"
        };

        Student[] students = parseCSV(csvData);

        System.out.println(generateCensusReport(students));
    }
}