//Base64Based
class Main {
  public static void main(String[] args) {
    (new Main()).init();
  }
  void print(Object o){ System.out.println(o);}
  void printt(Object o){ System.out.print(o);}

  //main

  void init(){
    //void values
    char[] sub = new char[52];
    sub[0] = 'A';
    sub[1] = 'B';
    sub[2] = 'C';
    sub[3] = 'D';
    sub[4] = 'E';
    sub[5] = 'F';
    sub[6] = 'G';
    sub[7] = 'H';
    sub[8] = 'I';
    sub[9] = 'J';
    sub[10] = 'K';
    sub[11] = 'L';
    sub[12] = 'M';
    sub[13] = 'N';
    sub[14] = 'O';
    sub[15] = 'P';
    sub[16] = 'Q';
    sub[17] = 'R';
    sub[18] = 'S';
    sub[19] = 'T';
    sub[20] = 'U';
    sub[21] = 'V';
    sub[22] = 'W';
    sub[23] = 'X';
    sub[24] = 'Y';
    sub[25] = 'Z';
    sub[26] = 'a';
    sub[27] = 'b';
    sub[28] = 'c';
    sub[29] = 'd';
    sub[30] = 'e';
    sub[31] = 'f';
    sub[32] = 'g';
    sub[33] = 'h';
    sub[34] = 'i';
    sub[35] = 'j';
    sub[36] = 'k';
    sub[37] = 'l';
    sub[38] = 'm';
    sub[39] = 'n';
    sub[40] = 'o';
    sub[41] = 'p';
    sub[42] = 'q';
    sub[43] = 'r';
    sub[44] = 's';
    sub[45] = 't';
    sub[46] = 'u';
    sub[47] = 'v';
    sub[48] = 'w';
    sub[49] = 'x';
    sub[50] = 'y';
    sub[51] = 'z';

    char[] sub2 = new char[52];
    sub2[0] = 'Y'; //A
    sub2[1] = 'Q'; //B
    sub2[2] = 'w'; //C
    sub2[3] = 'R'; //D
    sub2[4] = '='; //E
    sub2[5] = 'g'; //F
    sub2[6] = 'W'; //G
    sub2[7] = 'A'; //H
    sub2[8] = 'S'; //I
    sub2[9] = 'q'; //J
    sub2[10] = 'T'; //K
    sub2[11] = 'a'; //L
    sub2[12] = 'G'; //M
    sub2[13] = 't'; //N
    sub2[14] = '2'; //O
    sub2[15] = '{'; //P
    sub2[16] = ';'; //Q
    sub2[17] = '}'; //R
    sub2[18] = '|'; //S
    sub2[19] = 'Z'; //T
    sub2[20] = '`'; //U
    sub2[21] = '!'; //V
    sub2[22] = 'y'; //W
    sub2[23] = '/'; //X
    sub2[24] = 'V'; //Y
    sub2[25] = '?'; //Z
    sub2[26] = '6'; //a
    sub2[27] = '0'; //b
    sub2[28] = '.'; //c
    sub2[29] = '3'; //d
    sub2[30] = ']'; //e
    sub2[31] = '@'; //f
    sub2[32] = 'H'; //g
    sub2[33] = '"'; //h
    sub2[34] = '~'; //i
    sub2[35] = '1'; //j
    sub2[36] = '$'; //k
    sub2[37] = '#'; //l
    sub2[38] = '9'; //m
    sub2[39] = '*'; //n
    sub2[40] = '7'; //o
    sub2[41] = '*'; //p
    sub2[42] = '('; //q
    sub2[43] = '_'; //r
    sub2[44] = '>'; //s
    sub2[45] = 'Z'; //t
    sub2[46] = '&'; //u
    sub2[47] = 'B'; //v
    sub2[48] = '<'; //w
    sub2[49] = 'D'; //x
    sub2[50] = 'F'; //y
    sub2[51] = ')'; //z
    
    String file = Input.readFile("original.txt");
    String encodedMsg = subEncryption(file,sub,sub2);
    Input.writeFile("Encode.txt",encodedMsg);

    String decodedMsg = subEncryption(encodedMsg, sub2, sub);
    Input.writeFile("Decode.txt", decodedMsg);
    
    
  }
  
  //other stuff

  String subEncryption(String s, char[] sub, char[] sub2){
    String bld="";
    char ch ='\0';
    int index=0;
    for(int x=0; x<=s.length()-1; x++){
      ch=s.charAt(x);
      index=indexOf(ch,sub);
      if(index!=-1){
        bld+=sub2[index];
      }
      else{
        bld+=ch;
      }
    }
    return bld;
  }
  
  int indexOf(char ch, char[] arry){
    for(int x=0; x<=arry.length-1; x++){
      if(arry[x]==ch){
        return x;
      }
    }
    return -1;
  }

}