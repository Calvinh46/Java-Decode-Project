//Caesar Cipher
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
    sub2[0] = 'g'; //A
    sub2[1] = 'h'; //B
    sub2[2] = 'i'; //C
    sub2[3] = 'j'; //D
    sub2[4] = 'k'; //E
    sub2[5] = 'l'; //F
    sub2[6] = 'm'; //G
    sub2[7] = 'n'; //H
    sub2[8] = 'o'; //I
    sub2[9] = 'p'; //J
    sub2[10] = 'q'; //K
    sub2[11] = 'r'; //L
    sub2[12] = 's'; //M
    sub2[13] = 't'; //N
    sub2[14] = 'u'; //O
    sub2[15] = 'v'; //P
    sub2[16] = 'w'; //Q
    sub2[17] = 'x'; //R
    sub2[18] = 'y'; //S
    sub2[19] = 'z'; //T
    sub2[20] = 'a'; //U
    sub2[21] = 'b'; //V
    sub2[22] = 'c'; //W
    sub2[23] = 'd'; //X
    sub2[24] = 'e'; //Y
    sub2[25] = 'f'; //Z
    sub2[26] = 'G'; //a
    sub2[27] = 'H'; //b
    sub2[28] = 'I'; //c
    sub2[29] = 'J'; //d
    sub2[30] = 'K'; //e
    sub2[31] = 'L'; //f
    sub2[32] = 'M'; //g
    sub2[33] = 'N'; //h
    sub2[34] = 'O'; //i
    sub2[35] = 'P'; //j
    sub2[36] = 'Q'; //k
    sub2[37] = 'R'; //l
    sub2[38] = 'S'; //m
    sub2[39] = 'T'; //n
    sub2[40] = 'U'; //o
    sub2[41] = 'V'; //p
    sub2[42] = 'W'; //q
    sub2[43] = 'X'; //r
    sub2[44] = 'Y'; //s
    sub2[45] = 'Z'; //t
    sub2[46] = 'A'; //u
    sub2[47] = 'B'; //v
    sub2[48] = 'C'; //w
    sub2[49] = 'D'; //x
    sub2[50] = 'E'; //y
    sub2[51] = 'F'; //z
    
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