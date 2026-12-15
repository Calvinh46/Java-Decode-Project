class Main {
  public static void main(String[] args) {
    (new Main()).init();
  }
  void print(Object o){ System.out.println(o);}
  void printt(Object o){ System.out.print(o);}

  //main

  void init(){
    //void values
    char[] sub = new char[5];
    sub[0] = 'a';
    sub[1] = 'e';
    sub[2] = 'i';
    sub[3] = 'o';
    sub[4] = 'u';

    char[] sub2 = new char[5];
    sub2[0] = '\u270c'; //Victory
    sub2[1] = '\u261c'; //Hand Point Left
    sub2[2] = '\u2706'; //Phone 
    sub2[3] = '\u2752'; //Lower Right Square
    sub2[4] = '\u272a'; //Circle Star

    print(indexOf('a',sub));
    print(indexOf('\u270c',sub2));

    print(indexOf('e',sub));
    print(indexOf('\u261c',sub2));

    print(indexOf('i',sub));
    print(indexOf('\u2706',sub2));

    print(indexOf('o',sub));
    print(indexOf('\u2752',sub2));

    print(indexOf('u',sub));
    print(indexOf('\u272a',sub2));
    
    String file = Input.readFile("Original.txt");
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