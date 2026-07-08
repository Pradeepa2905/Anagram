package com.java;

public class Anagram_Code {
	
	public static void main(String[] args)
	{
		String str1="listen";
		String str2="silent";
		
		if(str1.length() != str2.length())
		{
			System.out.println("Not Anagram");
			return;
		}
		
		boolean isAnagram=true;
		
		for(int i=0;i<str1.length();i++)
		{
			char ch=str1.charAt(i);
			int index=str2.indexOf(ch);
			
			if(index == -1)
			{
				isAnagram=false;
				break;
			}
			
			str2=str2.substring(0,index)+str2.substring(index+1);
		}
		
		if(isAnagram == true)
		{
			System.out.println("Anagram");
		}
		else
		{
			System.out.println("Not Anagram");
		}
	}

}
