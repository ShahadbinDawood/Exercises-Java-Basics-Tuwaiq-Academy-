import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        /*
        // q1
        System.out.println("what is your weight (in kilograms pleas ) ? ");
        int weight = input.nextInt();
        System.out.println("what is your height (in meters pleas ) ? ");
        double height = input.nextDouble();
        double bmi = (weight/(height*height));
        System.out.println("your BMI is : "+bmi);
        //اخذت مدخل من المستخدم و ادخلتها في فورملا استخراج ال bmi

         */
        /*
        //q2
        System.out.println("what is your total marks ?  ");
        double totalMarks = input.nextInt();
        System.out.println("what is your obtained marks ? ");
        double obtainedMarks = input.nextInt();
        System.out.println("percentage = "+((obtainedMarks/totalMarks)*100)+"%");
        //قسمت الدرجة الي حصل عليها علي المجموع و ضربته في ١٠٠ عشان اطلع النسبة
        */
        /*
        //q3
        System.out.println("what currency you want to exchange with USD ?  ");
        String currency = input.nextLine();
        System.out.println("what is the exchange rate for the currency  ?  ");
        double exchangeRate = input.nextDouble();
        System.out.println("what is the amount of  money (in USD) you want to  exchange ?  ");
        int amount = input.nextInt();
        System.out.println("the amount in "+currency+" = "+(amount*exchangeRate));
        //سالت عن العمله و كم هو نسبة التحويل بينها و بين الدولار الامريكي ثم ضربتها في المبلغ المرغوب تحويله

         */
        //q4
        /*
        System.out.println("what do you want to input  ");
        String stringInput = input.nextLine();
        StringBuilder stringBuilder = new StringBuilder(stringInput);
        System.out.println("Length of the string : "+stringInput.length()+" and the reversed string is : "+stringBuilder.reverse());
        // السترنق بلدر فيه ميثود تعكس لك النص مثل ما احنا نبي فاستعيتها و حسبت الطول

         */

        /*
        //q5
        System.out.println("what is the sentence you want to extract from ? ");
        String sentence = input.nextLine();
        System.out.println("where do you want it to start ? ");
        int startIndex = input.nextInt();
        System.out.println("where do you want it to end ? ");
        int endIndex = input.nextInt();


        System.out.println(sentence.subSequence(startIndex,endIndex));
        //طلبت الجمله و الاندكس الي يبيه ثم استخدمت ميثود ال subSequence

         */


        /*
        //q6
        System.out.println("what is the sentence ? ");
        String sentence = input.nextLine();
        System.out.println("what is the keyword ? ");
        String keyword = input.nextLine();
        if(sentence.contains(keyword)){
            System.out.println("the keyword :\" "+keyword +"\" is present");
        }else System.out.println("the keyword :\""+keyword +"\" is NOT present");
        //اخذت النص ثم الكلمه المطلوبه استخدمت ميثود كونتين الي ترجع لي صح او خطاد ثم دخلتها ل if عشان اتكد اذا موجوده  اطبع الرساله انها موجوده

         */
        /*
        //q7
        System.out.println("what is the sentence you want edite   ? ");
        String sentence = input.nextLine();
        System.out.println("what is the word you want to replace   ? ");
        String wordToReplace = input.nextLine();
        System.out.println("what do you want to replace it with   ? ");
        String wordReplacement = input.nextLine();
        System.out.println(sentence.replace(wordToReplace,wordReplacement));
        //استخدمت ميثود ريبليس عشان ابدل الكلمات


         */
        //q8
        System.out.println("what is the your  first word ? ");
        String firstWord = input.nextLine();
        System.out.println("what is the your  second  word ? ");
        String secondWord = input.nextLine();
        if(firstWord.equalsIgnoreCase(secondWord)){
            System.out.println("Strings are equal");
        }else System.out.println("Strings are not equal");
        //equalsIgnoreCase استخمت ميثود
        //الي اساسا مخرجها صح او خطاء ثم استخدمت if



    }
}