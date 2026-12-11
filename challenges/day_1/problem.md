
**Topic**:Variables, Data Types & Type Conversion\
**Difficulty**:Beginner\
**Objective**:How Java handles primitive types and type conversion in actual execution\

---
**Problem:Employee Salary Calculator**\
Write a Program that:\
1. Declares and employee's basic salary as an int.<br>
2. Declares HRA as double.<br>
3. Declares bonus as an int. <br>
4. Calculates the total salary.<br>
5. Calculates the average monthly salary over 12 months.<br>
6. Prints both results.<br>

**Additional requirements**:

* Store the total salary in a double.
* Store the average in a double.
* Do not use var.
* Do not use hardcoded results in print statements.a

**Conceptual questions**
Answer these alongside your code:

1. What happens if you store a double value in an int variable?
2. What’s the difference between implicit and explicit type conversion?
3. Consider:

    int a = 10;
    int b = 3;
    double result = a / b;
    System.out.println(result);
    
What gets printed, and why?

4. How would you modify the expression to obtain the decimal result?

**Answers:**\
1. if I store double value in an int variable java compiler through an error , because int container(4 byte) is smaller than double(8 byte) (WRONG REASONING).It means there is loss of fraction or magnitude. that is why java does not do automatic narrowing conversion. It ask you to do, so that it confirms that you are the one who wants the narrowing.for instance - (int) 12e20 -> this will clamp to maximum value of int , (byte) 130 -> -126. that is why its need your confirmation that "I know it will change the value, do it anyway".\
   why wrong reasoning: long a = b, where b is float type, even size of long is greater than float. still for this compiler through an error. what's matter is types range and whether it holds fraction.float cover larger range than long but long could not hold fraction. on the other hand storing long in float is ok.
2. **implicit** type conversion , also known as automatic type casting perform by compiler itself. for instance trying to storing int value in double.
	**explicit** type conversion is about telling compiler specifically that convert this data type in described data type for instance trying to storing double
	value in int , when you specified its type like (int) value , it will turncate fraction values and store integer part of double value in int varialbe.
3. it will print 3.0 because a/b is integer division which truncate the fraction value so instead of getting 3.333 we will get 3.0
4. To keep the fraction value when dividing two int value, One of the value must be floating point type at the moment of division. For this you can either use explicit conversion as (double)a/b or add 0.0 like (a+0.0)/b . but doing it later after division is too late because integer division already truncated the fraction.
