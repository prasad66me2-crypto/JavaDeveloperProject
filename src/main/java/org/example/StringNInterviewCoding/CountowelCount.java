package org.example.StringNInterviewCoding;

import java.util.stream.Collectors;

public class CountowelCount {


    public String getStringAsOvwelCount(String str){
           String vowels="aeiouAEIOU";
             int vowlecount=0;
             StringBuffer stringBuffer=new StringBuffer();
  str.chars().mapToObj(c->(char)c).filter(f->"aeiouAEIOU".indexOf(f) !=-1)
          .map(String::valueOf).forEach(System.out::print);
  // if i want to count all vowels and all consonents
             for(int i=0;i<=str.length()-1;i++){
                 char ch=str.charAt(i);
            if(vowels.indexOf(ch)!=-1){
                vowlecount++;
            }
            else {
                if(vowlecount==0){
                   stringBuffer.append(str.charAt(i));
                }else {
                    stringBuffer.append(vowlecount).append(str.charAt(i-1));
                    vowlecount=0;
                }}
        }
        return  stringBuffer.toString();
    }

    public static void main(String[] orguments){

     //   String str="wwiioooenfsnvnskssddsllee";
        String str="qqwwtttllyymmm";

        //output =2q2w3t2l2y3m
        int count=0;
        StringBuffer stringBuffer=new StringBuffer();
        for(int i=0;i<str.length()-1;i++){
            if(str.charAt(i)==str.charAt(i+1)){
                count++;
            }
            else {
                if(count>1) {
                    stringBuffer.append(str.charAt(i)).append(count);
                    count = 0;
                }
                else{
                    stringBuffer.append(count);
                }

            }
        }
        System.out.println("char count form string "+stringBuffer.toString());

           CountowelCount obj=new CountowelCount();
           // i can return  the results from if it ssam objects
           String strvalue=obj.getStringAsOvwelCount("aeeettmmrtoooplm");
           System.out.println(strvalue);


    }

}
