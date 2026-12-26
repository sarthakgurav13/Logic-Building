#include<stdio.h>
#include<stdlib.h>

int main()
{
    char sName[30];
    
    printf("Enter your name : \n");
    scanf("%[^'\n']s", sName);          //[^'\n'] is used to take input of multiple words.

    printf("Wellcome %s \n", sName);
    
    return EXIT_SUCCESS;
}
