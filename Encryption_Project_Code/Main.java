class Main {
  public static void main(String[] args) {
    (new Main()).init();
  }
  void print(Object o){ System.out.println(o);}
  void printt(Object o){ System.out.print(o);}

  void init(){

    char[] alph = new char[62];
    alph[0] = 'a'; 
    alph[1] = 'b'; 
    alph[2] = 'c';
    alph[3] = 'd'; 
    alph[4] = 'e';
    alph[5] = 'f'; 
    alph[6] = 'g'; 
    alph[7] = 'h';
    alph[8] = 'i'; 
    alph[9] = 'j';
    alph[10] = 'k'; 
    alph[11] = 'l'; 
    alph[12] = 'm';
    alph[13] = 'n'; 
    alph[14] = 'o';
    alph[15] = 'p'; 
    alph[16] = 'q'; 
    alph[17] = 'r';
    alph[18] = 's'; 
    alph[19] = 't';
    alph[20] = 'u'; 
    alph[21] = 'v'; 
    alph[22] = 'w';
    alph[23] = 'x'; 
    alph[24] = 'y';
    alph[25] = 'z';
    alph[26] = 'A'; 
    alph[27] = 'B'; 
    alph[28] = 'C';
    alph[29] = 'D'; 
    alph[30] = 'E';
    alph[31] = 'F'; 
    alph[32] = 'G'; 
    alph[33] = 'H';
    alph[34] = 'I'; 
    alph[35] = 'J';
    alph[36] = 'K'; 
    alph[37] = 'L'; 
    alph[38] = 'M';
    alph[39] = 'N'; 
    alph[40] = 'O';
    alph[41] = 'P'; 
    alph[42] = 'Q'; 
    alph[43] = 'R';
    alph[44] = 'S'; 
    alph[45] = 'T';
    alph[46] = 'U'; 
    alph[47] = 'V'; 
    alph[48] = 'W';
    alph[49] = 'X'; 
    alph[50] = 'Y';
    alph[51] = 'Z';
    alph[52] = '0';
    alph[53] = '1';
    alph[54] = '2';
    alph[55] = '3';
    alph[56] = '4';
    alph[57] = '5';
    alph[58] = '6';
    alph[59] = '7';
    alph[60] = '8';
    alph[61] = '9';


    char[] uni = new char[62];
    uni[0] = 5792; //a
    uni[1] = 5793; 
    uni[2] = 5794;
    uni[3] = 5795; 
    uni[4] = 5796;
    uni[5] = 5797; 
    uni[6] = 5798; 
    uni[7] = 5799;
    uni[8] = 5800; 
    uni[9] = 5801;
    uni[10] = 5802; 
    uni[11] = 5803; 
    uni[12] = 5804;
    uni[13] = 5805; 
    uni[14] = 5806;
    uni[15] = 5807; 
    uni[16] = 5808; 
    uni[17] = 5809;
    uni[18] = 5810; 
    uni[19] = 5811;
    uni[20] = 5812; 
    uni[21] = 5813; 
    uni[22] = 5814;
    uni[23] = 5815; 
    uni[24] = 5816;
    uni[25] = 5817; //z
    uni[26] = 5818; //A
    uni[27] = 5819; 
    uni[28] = 5820;
    uni[29] = 5821; 
    uni[30] = 5822;
    uni[31] = 5823; 
    uni[32] = 5824; 
    uni[33] = 5825;
    uni[34] = 5826; 
    uni[35] = 5827;
    uni[36] = 5828; 
    uni[37] = 5829; 
    uni[38] = 5830;
    uni[39] = 5831; 
    uni[40] = 5832;
    uni[41] = 5833; 
    uni[42] = 5834; 
    uni[43] = 5835;
    uni[44] = 5836; 
    uni[45] = 5837;
    uni[46] = 5838; 
    uni[47] = 5839; 
    uni[48] = 5840;
    uni[49] = 5841; 
    uni[50] = 5842;
    uni[51] = 5843; //Z
    uni[52] = 5844; //0
    uni[53] = 5845;
    uni[54] = 5846;
    uni[55] = 5847;
    uni[56] = 5848;
    uni[57] = 5849;
    uni[58] = 5850;
    uni[59] = 5851;
    uni[60] = 5852;
    uni[61] = 5853;
      

    print(indexOf('e',alph));
    print(indexOf((char)5796,uni));
    
    String file = Input.readFile("Original.txt");
    String reversedMsg = reverseWords(file); 
    String shiftedMsg = shiftMsg(reversedMsg,alph,uni);
    String encodedMsg = subEncryption(shiftedMsg,alph,uni);
    Input.writeFile("Encode.txt",encodedMsg);

    String encodedMsg2 = Input.readFile("Encode.txt");
    String turnbackMsg = subEncryption(encodedMsg2, uni, alph); 
    String unshiftedMsg = uncodeMsg(turnbackMsg, alph, uni);   
    String decodedMsg = reverseWords(unshiftedMsg);   
    Input.writeFile("Decode.txt", decodedMsg);

  }

  String shiftMsg(String s, char[] alph, char[] uni){
    int shift = randInt(1, 26);
    char keyChar = (char)(5792 + shift);
    String bld = "" + keyChar;

    for(int x = 0; x <= s.length() - 1; x++){
      char ch = s.charAt(x);
      int ascii = (int) ch;

      if(ascii >= 'A' && ascii <= 'Z'){
        ascii += shift;
        if(ascii > 'Z'){
          ascii -= 26;
        }
      }
      else if(ascii >= 'a' && ascii <= 'z'){
        ascii += shift;
        if(ascii > 'z'){
          ascii -= 26;
        }
      }


      ch = (char) ascii;
      bld += ch;
    }
    return bld;
  }


  String subEncryption(String s, char[] alph, char[] uni){
    String bld="";
    char ch ='\0';
    int index=0;
    for(int x=0; x<=s.length()-1; x++){
      ch=s.charAt(x);
      index=indexOf(ch,alph);
      if(index!=-1){
        bld+=uni[index];
      }
      else{
        bld+=ch;
      }
    }
    return bld;
  }

  String uncodeMsg(String s, char[] alph, char[] uni) {
    char keyChar = s.charAt(0);
    int shift = indexOf(keyChar, alph);
    String bld = "";

    for(int x = 1; x <= s.length() - 1; x++){
      char ch = s.charAt(x);
      int ascii = (int) ch;

      if(ascii >= 'A' && ascii <= 'Z'){
        ascii -= shift;
        if(ascii < 'A'){
          ascii += 26;
        }
        }
        else if(ascii >= 'a' && ascii <= 'z'){
          ascii -= shift;
          if(ascii < 'a'){
            ascii += 26;
          }
        }

        ch = (char) ascii;
        bld += ch;
    }
    return bld;
}

  String reverseWords(String s){
    String bld = "";
    String word = "";

    for(int x = 0; x <= s.length() - 1; x++){
      char ch = s.charAt(x);

      if((ch >= 'a' && ch <= 'z') || (ch >= 'A' && ch <= 'Z') || (ch >= '0' && ch <= '9')){
        word = ch + word;
      }else{
        bld += word + ch;
        word = "";
      }
    }

    bld += word;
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
  int randInt(int lower, int upper){
    int range = upper - lower;
    return (int)(Math.random()*range+lower);
  }

}

