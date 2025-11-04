import java.util.*;
class chess
{
    int i,j,c,m;String s;static String a[][]=new String[9][9];;//i and j provide the resting position of  piece
    //allocating memory
    static int meWhite[]={71,72,73,74,75,76,77,78,81,82,83,84,85,86,87,88};
    static String WhiteChar[]={"♙","♙","♙","♙","♙","♙","♙","♙","♖","♘","♗","♕","♔","♗","♘","♖"};
    static   int meBlack[]={21,22,23,24,25,26,27,28,11,12,13,14,15,16,17,18};
    static String BlackChar[]={"♟","♟","♟","♟","♟","♟","♟","♟","♜","♞","♝","♛","♚","♝","♞","♜"};
    static int index[]=new int[20]; 
    static String ch[]=new String[20];
    static int ex=0;static int el=0;
    chess(int a,int b,String str,int o,int p)//i-ini row, j-ini column
    {
        i=a;j=b;s=str;c=o;m=p;
    }

    static boolean KnightW(chess x,int m,int n)
    {
        if(x.c==2)
            return false;
        if(((x.i-2==m&&(x.j-1==n||x.j+1==n))||(x.i+2==m&&(x.j-1==n||x.j+1==n))||(x.i-1==m&&(x.j-2==n||x.j+2==n))||(x.i+1==m&&(x.j-2==n||x.j+2==n)))&&a[m][n]!="♕"&&a[m][n]!="♙"&&a[m][n]!="♔"&&a[m][n]!="♗"&&a[m][n]!="♖"&&a[m][n]!="♘")
        {
            return true;
        }
        else
            return false;

    }

    static boolean KnightB(chess x,int m,int n)
    {
        if(x.c==2)
            return false;
        if((x.i-2==m&&(x.j-1==n||x.j+1==n))||(x.i+2==m&&(x.j-1==n||x.j+1==n))||(x.i-1==m&&(x.j-2==n||x.j+2==n))||(x.i+1==m&&(x.j-2==n||x.j+2==n))&&a[m][n]!="♛"&&a[m][n]!="♟"&&a[m][n]!="♚"&&a[m][n]!="♝"&&a[m][n]!="♜"&&a[m][n]!="♞")
        {
            return true;
        }
        else
            return false;

    }

    static boolean RookW(chess x,int m,int n)
    { 
        if(x.c==2)
            return false;
        if((x.i==m||x.j==n)&&a[m][n]!="♕"&&a[m][n]!="♙"&&a[m][n]!="♔"&&a[m][n]!="♗"&&a[m][n]!="♖"&&a[m][n]!="♘")
        {

            if(rectangularFileCheck(x,m,n)==true)
            {
                return true;
            }
            else
                return false;
        }
        return false;
    }

    static boolean RookB(chess x,int m,int n)
    { 
        if(x.c==2)
            return false;
        if((x.i==m||x.j==n)&&a[m][n]!="♛"&&a[m][n]!="♟"&&a[m][n]!="♚"&&a[m][n]!="♝"&&a[m][n]!="♜"&&a[m][n]!="♞")
        {

            if(rectangularFileCheck(x,m,n)==true)
            {
                return true;
            }
            else
                return false;
        }
        return false;
    }

    static boolean rectangularFileCheck(chess x,int m,int n)//checks both hori and vertical file is completely empty or not
    {
        int r=x.i;
        int c=x.j;
        int difFac=0;int flag=0;
        if(r==m)
            difFac=Math.abs(c-n);
        else if(c==n)
            difFac=Math.abs(r-m);
        if(x.j==n)//We moving vertically
        {
            if(x.i>m)//check if we going up the file
            {
                for(int k=1;k<difFac;k++)
                {
                    --r;
                    if(a[r][c]=="⬛"||a[r][c]=="⬜")//check if file is empty or not
                    {
                        continue;
                    }
                    else
                        return false;
                }
            }
            else if(x.i<m)//if going down the file
            {
                for(int k=1;k<difFac;k++)
                {
                    ++r;
                    if(a[r][c]=="⬛"||a[r][c]=="⬜")//check if file is empty or not
                    {
                        continue;

                    }
                    else
                        return false;
                }

            }
        }
        else if(x.i==m)//We moving Horizontally
        {
            if(x.j<n)//check if we going right the file
            {
                for(int k=1;k<difFac;k++)
                {
                    ++c;
                    if(a[r][c]=="⬛"||a[r][c]=="⬜")//check if file is empty or not
                    {
                        continue;

                    }
                    else
                        return false;
                }

            }
            else if(x.j>n)//if we going left the file
            {
                for(int k=1;k<difFac;k++)
                {
                    --c;
                    if(a[r][c]=="⬛"||a[r][c]=="⬜")//check if file is empty or not
                    {
                        continue;

                    }
                    else
                        return false;
                }

            }
        }
        return true;
    }

    static boolean BishopW(chess x,int m,int n)
    {
        if(x.c==2)
            return false;
        if(Math.abs(m-x.i)==Math.abs(n-x.j)&&a[m][n]!="♕"&&a[m][n]!="♙"&&a[m][n]!="♔"&&a[m][n]!="♗"&&a[m][n]!="♖"&&a[m][n]!="♘")
        {
            if(diagonalFileCheck(x,m,n)==true)
            {
                return true;
            }
            else
                return false;
        }
        else
            return false;
    }

    static boolean BishopB(chess x,int m,int n)
    {
        if(x.c==2)
            return false;
        if(Math.abs(m-x.i)==Math.abs(n-x.j)&&a[m][n]!="♛"&&a[m][n]!="♟"&&a[m][n]!="♚"&&a[m][n]!="♝"&&a[m][n]!="♜"&&a[m][n]!="♞")
        {
            if(diagonalFileCheck(x,m,n)==true)
            {
                return true;
            }
            else
                return false;
        }
        else
            return false;
    }

    static boolean diagonalFileCheck(chess x,int m,int n)//checks if diagonal File is completely empty or not
    {
        int r=x.i;
        int c=x.j;
        int difFac=Math.abs(x.j-n);int flag=0;
        if(x.i>m)//checks if its a going-up diagonal
        {
            if(x.j>n)//diagonal going left
            {
                for(int k=1;k<difFac;k++)
                {
                    --r;--c;
                    if(a[r][c]=="⬛"||a[r][c]=="⬜")//check if file is empty or not
                    {
                        continue;

                    }
                    else
                        return false;
                }

            }
            else if(x.j<n)//diagonal going right
            {
                for(int k=1;k<difFac;k++)
                {
                    --r;++c;
                    if(a[r][c]=="⬛"||a[r][c]=="⬜")//check if file is empty or not
                    {
                        continue;

                    }
                    else
                        return false;
                }

            }

        }
        else if(x.i<m)//if its going down diagonal
        {
            if(x.j>n)//diagonal going left
            {
                for(int k=1;k<difFac;k++)
                {
                    ++r;--c;
                    if(a[r][c]=="⬛"||a[r][c]=="⬜")//check if file is empty or not
                    {
                        continue;

                    }
                    else
                        return false;
                }

            }
            else if(x.j<n)//diagonal going right
            {
                ++r;++c;
                for(int k=1;k<difFac;k++)
                {
                    if(a[r][c]=="⬛"||a[r][c]=="⬜")//check if file is empty or not
                    {
                        continue;

                    }
                    else
                        return false;
                }

            }            
        }
        return true;
    }

    static boolean QueenW(chess x,int m,int n)
    {
        if(x.c==2)
            return false;
        if(Math.abs(m-x.i)==Math.abs(n-x.j)&&a[m][n]!="♕"&&a[m][n]!="♙"&&a[m][n]!="♔"&&a[m][n]!="♗"&&a[m][n]!="♖"&&a[m][n]!="♘")
        {
            if(diagonalFileCheck(x,m,n)==true)
            {
                return true;
            }
        }
        else if((x.i==m||x.j==n)&&a[m][n]!="♕"&&a[m][n]!="♙"&&a[m][n]!="♔"&&a[m][n]!="♗"&&a[m][n]!="♖"&&a[m][n]!="♘")
        {
            if(rectangularFileCheck(x,m,n)==true)
            {
                return true;
            }
        }
        return false;
    }

    static boolean QueenB(chess x,int m,int n)
    {
        if(x.c==2)
            return false;
        if(Math.abs(m-x.i)==Math.abs(n-x.j)&&a[m][n]!="♛"&&a[m][n]!="♟"&&a[m][n]!="♚"&&a[m][n]!="♝"&&a[m][n]!="♜"&&a[m][n]!="♞")
        {
            if(diagonalFileCheck(x,m,n)==true)
            {
                return true;
            }
        }
        else if((x.i==m||x.j==n)&&a[m][n]!="♛"&&a[m][n]!="♟"&&a[m][n]!="♚"&&a[m][n]!="♝"&&a[m][n]!="♜"&&a[m][n]!="♞")
        {
            if(rectangularFileCheck(x,m,n)==true)
            {
                return true;
            }
        }
        return false;
    }

    static boolean KingW(chess x,int m,int n)
    {
        if(((Math.abs(m-x.i)==1&&Math.abs(n-x.j)==1)||(x.i==m&&(x.j+1==n||x.j-1==n))||(x.j==n&&(x.i+1==m||x.i-1==m)))&&a[m][n]!="♕"&&a[m][n]!="♙"&&a[m][n]!="♔"&&a[m][n]!="♗"&&a[m][n]!="♖"&&a[m][n]!="♘")
        {
            return true;//for the object x its intial position gets updated to the new position where it is moved to
        }
        else
            return false;

    }

    static boolean KingB(chess x,int m,int n)
    {
        if(((Math.abs(m-x.i)==1&&Math.abs(n-x.j)==1)||(x.i==m&&(x.j+1==n||x.j-1==n))||(x.j==n&&(x.i+1==m||x.i-1==m)))&&a[m][n]!="♛"&&a[m][n]!="♟"&&a[m][n]!="♚"&&a[m][n]!="♝"&&a[m][n]!="♜"&&a[m][n]!="♞")
        {
            return true;//for the object x its intial position gets updated to the new position where it is moved to
        }
        else
            return false;

    }

    static boolean PawnW(chess x,int m,int n)
    {
        System.out.println(x.i+"  "+x.j+"  "+m+"  "+n);

        if(x.c==2)
            return false;
        if(x.c==0)
        {
            if((((x.i-1==m||x.i-2==m)&&x.j==n)||(x.i-1==m&&(x.j-1==n||x.j+1==n)))&&a[m][n]!="♕"&&a[m][n]!="♙"&&a[m][n]!="♔"&&a[m][n]!="♗"&&a[m][n]!="♖"&&a[m][n]!="♘")
            {
                x.c=1;
                return true;
            }
            else
                return false;
        }
        else if((a[m][n]=="⬛"||a[m][n]=="⬜")&&a[m][n]!="♕"&&a[m][n]!="♙"&&a[m][n]!="♔"&&a[m][n]!="♗"&&a[m][n]!="♖"&&a[m][n]!="♘")
        {
            if(x.i-1==m&&x.j==n)
            {
                return true;
            }
            else
                return false;
        }
        else
        {
            if(x.i-1==m&&(x.j-1==n||x.j+1==n)&&a[m][n]!="♕"&&a[m][n]!="♙"&&a[m][n]!="♔"&&a[m][n]!="♗"&&a[m][n]!="♖"&&a[m][n]!="♘")
            {
                return true;
            }
            else
                return false;
        }

    }

    static boolean PawnB(chess x,int m,int n)
    {
        if(x.c==2)
            return false;
        if(x.c==0)
        {
            if(((x.i+1==m||x.i+2==m)&&x.j==n||(x.i+1==m&&(x.j-1==n||x.j+1==n)&&(a[m][n]!="⬛"&&a[m][n]!="⬜")))&&a[m][n]!="♛"&&a[m][n]!="♟"&&a[m][n]!="♚"&&a[m][n]!="♝"&&a[m][n]!="♜"&&a[m][n]!="♞")
            {
                x.c=1;
                return true;
            }
            else
                return false;
        }
        else if((a[m][n]=="⬛"||a[m][n]=="⬜")&&a[m][n]!="♛"&&a[m][n]!="♟"&&a[m][n]!="♚"&&a[m][n]!="♝"&&a[m][n]!="♜"&&a[m][n]!="♞")
        {
            if(x.i+1==m&&x.j==n)
            {
                return true;
            }
            else
                return false;
        }
        else
        {
            if(x.i+1==m&&(x.j-1==n||x.j+1==n)&&a[m][n]!="♛"&&a[m][n]!="♟"&&a[m][n]!="♚"&&a[m][n]!="♝"&&a[m][n]!="♜"&&a[m][n]!="♞")
            {
                return true;
            }
            else
                return false;
        }

    }

    static boolean KingCheckWhite(chess x1,chess x2,chess x3,chess x4,chess x5,chess x6,chess x7,chess x8,chess x9,chess x10,chess x11,chess x12,chess x13,chess x14,chess x15,chess x16,chess x17)
    {
        int cp=((x17.i*10)+x17.j);
        if(QueenB(x2,cp/10,cp%10))
        {              System.out.println(x2.s+"is keeping check");        return true;        }

        if(KnightB(x3,cp/10,cp%10))
        {                     System.out.println(x3.s+"is keeping check");     return true;        }

        if(KnightB(x4,cp/10,cp%10))
        {            System.out.println(x4.s+"is keeping check");   return true;         }

        if(BishopB(x5,cp/10,cp%10))
        {            System.out.println(x5.s+"is keeping check");            return true;        }

        if(BishopB(x6,cp/10,cp%10))
        {                  System.out.println(x6.s+"is keeping check");       return true;        }

        if(RookB(x7,cp/10,cp%10))
        {                   System.out.println(x7.s+"is keeping check");      return true;        }

        if(RookB(x8,cp/10,cp%10))
        {                  System.out.println(x8.s+"is keeping check");      return true;        }

        if(PawnB(x9,cp/10,cp%10))
        {                   System.out.println(x9.s+"is keeping check");    return true;        }

        if(PawnB(x10,cp/10,cp%10))
        {                   System.out.println(x10.s+"is keeping check");       return true;        }

        if(PawnB(x11,cp/10,cp%10))
        {                  System.out.println(x11.s+"is keeping check");     return true;        }

        if(PawnB(x12,cp/10,cp%10))
        {                System.out.println(x12.s+"is keeping check");      return true;        }

        if(PawnB(x13,cp/10,cp%10))
        {                System.out.println(x13.s+"is keeping check");          return true;        }

        if(PawnB(x14,cp/10,cp%10))
        {                 System.out.println(x14.s+"is keeping check");      return true;        }

        if(PawnB(x15,cp/10,cp%10))
        {                 System.out.println(x15.s+"is keeping check");         return true;        }

        if(PawnB(x16,cp/10,cp%10))
        {                 System.out.println(x16.s+"is keeping check");       return true;        }
        return false;
    }

    static boolean KingCheckBlack(chess x1,chess x2,chess x3,chess x4,chess x5,chess x6,chess x7,chess x8,chess x9,chess x10,chess x11,chess x12,chess x13,chess x14,chess x15,chess x16,chess x17)
    {
        int cp=((x17.i*10)+x17.j);

        if(QueenW(x2,cp/10,cp%10))
        {                 return true;        }

        if(KnightW(x3,cp/10,cp%10))
        {                 return true;        }

        if(KnightW(x4,cp/10,cp%10))
        {                 return true;        }

        if(BishopW(x5,cp/10,cp%10))
        {                    return true;        }

        if(BishopW(x6,cp/10,cp%10))
        {                   return true;        }

        if(RookW(x7,cp/10,cp%10))
        {                 return true;        }

        if(RookW(x8,cp/10,cp%10))
        {                     return true;        }

        if(PawnW(x9,cp/10,cp%10))
        {                  return true;        }

        if(PawnW(x10,cp/10,cp%10))
        {                    return true;        }

        if(PawnW(x11,cp/10,cp%10))
        {                     return true;        }

        if(PawnW(x12,cp/10,cp%10))
        {                      return true;        }

        if(PawnW(x13,cp/10,cp%10))
        {                     return true;        }

        if(PawnW(x14,cp/10,cp%10))
        {                     return true;        }

        if(PawnW(x15,cp/10,cp%10))
        {                     return true;        }

        if(PawnW(x16,cp/10,cp%10))
        {                     return true;        }
        return false;
    }

    static void reverse(chess x,int m,int n,int p)
    {
        if(p==1)
        {
            meWhite[m]=n;
            x.m=n;
            x.i=x.m/10;
            x.j=x.m%10;
        }
        else if(p==2)
        {
            meBlack[m]=n;
            x.m=n;
            x.i=x.m/10;
            x.j=x.m%10;
        }
    }

    static void storeBoard()
    {

        a[0][0]="";
        for(int m=1;m<=8;m++)
            a[0][m]=m+"";
        for(int m=1;m<=8;m++)
            a[m][0]=m+"";
        for(int m=1;m<=8;m++)
            for(int n=1;n<=8;n++)
            {
                if((m+n)%2==0)
                    a[m][n]="⬛";
                else
                    a[m][n]="⬜";
            }
        for(int m=ex;m<20;m++){
            ch[m]="";index[m]=88;}
    }

    static void storeWhite(chess x1,chess x2,chess x3,chess x4,chess x5,chess x6,chess x7,chess x8,chess x9,chess x10,chess x11,chess x12,chess x13,chess x14,chess x15,chess x16)
    {
        a[(x1.m)/10][(x1.m)%10]=x1.s;a[(x2.m)/10][(x2.m)%10]=x2.s;a[(x3.m)/10][(x3.m)%10]=x3.s;a[(x4.m)/10][(x4.m)%10]=x4.s;a[(x5.m)/10][(x5.m)%10]=x5.s;a[(x6.m)/10][(x6.m)%10]=x6.s;a[(x7.m)/10][(x7.m)%10]=x7.s;a[(x8.m)/10][(x8.m)%10]=x8.s;
        a[(x9.m)/10][(x9.m)%10]=x9.s;a[(x10.m)/10][(x10.m)%10]=x10.s;a[(x11.m)/10][(x11.m)%10]=x11.s;a[(x12.m)/10][(x12.m)%10]=x12.s;a[(x13.m)/10][(x13.m)%10]=x13.s;a[(x14.m)/10][(x14.m)%10]=x14.s;a[(x15.m)/10][(x15.m)%10]=x15.s;a[(x16.m)/10][(x16.m)%10]=x16.s;
    }

    static void storeBlack(chess x1,chess x2,chess x3,chess x4,chess x5,chess x6,chess x7,chess x8,chess x9,chess x10,chess x11,chess x12,chess x13,chess x14,chess x15,chess x16)
    {
        a[(x1.m)/10][(x1.m)%10]=x1.s;a[(x2.m)/10][(x2.m)%10]=x2.s;a[(x3.m)/10][(x3.m)%10]=x3.s;a[(x4.m)/10][(x4.m)%10]=x4.s;a[(x5.m)/10][(x5.m)%10]=x5.s;a[(x6.m)/10][(x6.m)%10]=x6.s;a[(x7.m)/10][(x7.m)%10]=x7.s;a[(x8.m)/10][(x8.m)%10]=x8.s;
        a[(x9.m)/10][(x9.m)%10]=x9.s;a[(x10.m)/10][(x10.m)%10]=x10.s;a[(x11.m)/10][(x11.m)%10]=x11.s;a[(x12.m)/10][(x12.m)%10]=x12.s;a[(x13.m)/10][(x13.m)%10]=x13.s;a[(x14.m)/10][(x14.m)%10]=x14.s;a[(x15.m)/10][(x15.m)%10]=x15.s;a[(x16.m)/10][(x16.m)%10]=x16.s;
    }

    static void showBoard()
    {
        a[0][0]="";
        for(int m=0;m<=8;m++)
        {
            System.out.println("\t\t");
            System.out.print("\t\t");
            for(int n=0;n<=8;n++)
                System.out.print(a[m][n]+"\t");
            System.out.println("\t\t");

        }
        System.out.println("\t\t");
        System.out.print("\t\t");
        for(int m=0;m<=ex;m++)
            System.out.print(ch[m]+"  ");
        System.out.println("\t\t");
    }

    static void eleminate(int r,int f)
    {

        if(r%2==0)
        {
            for(int meVar=0;meVar<16;meVar++)
            {
                if(meBlack[meVar]==f){
                    meBlack[meVar]=00;
                    ch[ex]=BlackChar[meVar];index[ex]=meVar;
                    ex++;break;}
            }
        }
        else
        {
            for(int meVar=0;meVar<16;meVar++)
            {
                if(meWhite[meVar]==f){
                    meWhite[meVar]=00;
                    ch[ex]=WhiteChar[meVar];index[ex]=meVar;
                    ex++;break;}
            }
        }

    }

    static void memoryUpdate(chess x1,chess x2,chess x3,chess x4,chess x5,chess x6,chess x7,chess x8,chess x9,chess x10,chess x11,chess x12,chess x13,chess x14,chess x15,chess x16,int p)
    {
        if(p==1)
        {
            x9.m=meWhite[0];x10.m=meWhite[1];
            x11.m=meWhite[2];x12.m=meWhite[3];
            x13.m=meWhite[4];x14.m=meWhite[5];
            x15.m=meWhite[6];x16.m=meWhite[7];
            x7.m=meWhite[8];x3.m=meWhite[9];
            x5.m=meWhite[10];x2.m=meWhite[11];
            x1.m=meWhite[12];x6.m=meWhite[13];
            x4.m=meWhite[14];x8.m=meWhite[15];
        }
        else if(p==2)
        {
            x9.m=meBlack[0];x10.m=meBlack[1];
            x11.m=meBlack[2];x12.m=meBlack[3];
            x13.m=meBlack[4];x14.m=meBlack[5];
            x15.m=meBlack[6];x16.m=meBlack[7];
            x7.m=meBlack[8];x3.m=meBlack[9];
            x5.m=meBlack[10];x1.m=meBlack[12];
            x2.m=meBlack[11];x6.m=meBlack[13];
            x4.m=meBlack[14];x8.m=meBlack[15];
        }
    }

    static void Update(chess x1,chess x2,chess x3,chess x4,chess x5,chess x6,chess x7,chess x8,chess x9,chess x10,chess x11,chess x12,chess x13,chess x14,chess x15,chess x16,int p)
    {
        if(p==1)
        {
            x1.i=meWhite[12]/10;x1.j=meWhite[12]%10;x2.i=meWhite[11]/10;x2.j=meWhite[11]%10;
            x3.i=meWhite[9]/10;x3.j=meWhite[9]%10;x4.i=meWhite[14]/10;x4.j=meWhite[14]%10;
            x5.i=meWhite[10]/10;x5.j=meWhite[10]%10;x6.i=meWhite[13]/10;x6.j=meWhite[13]%10;
            x7.i=meWhite[8]/10;x7.j=meWhite[8]%10;x8.i=meWhite[15]/10;x8.j=meWhite[15]%10;
            x9.i=meWhite[0]/10;x9.j=meWhite[0]%10;x10.i=meWhite[1]/10;x10.j=meWhite[1]%10;
            x11.i=meWhite[2]/10;x11.j=meWhite[2]%10;x12.i=meWhite[3]/10;x12.j=meWhite[3]%10;
            x13.i=meWhite[4]/10;x13.j=meWhite[4]%10;x14.i=meWhite[5]/10;x14.j=meWhite[5]%10;
            x15.i=meWhite[6]/10;x15.j=meWhite[6]%10;x16.i=meWhite[7]/10;x16.j=meWhite[7]%10;
        }
        else if(p==2)
        {
            x1.i=meBlack[12]/10;x1.j=meBlack[12]%10;x2.i=meBlack[11]/10;x2.j=meBlack[11]%10;
            x3.i=meBlack[9]/10;x3.j=meBlack[9]%10;x4.i=meBlack[14]/10;x4.j=meBlack[14]%10;
            x5.i=meBlack[10]/10;x5.j=meBlack[10]%10;x6.i=meBlack[13]/10;x6.j=meBlack[13]%10;
            x7.i=meBlack[8]/10;x7.j=meBlack[8]%10;x8.i=meBlack[15]/10;x8.j=meBlack[15]%10;
            x9.i=meBlack[0]/10;x9.j=meBlack[0]%10;x10.i=meBlack[1]/10;x10.j=meBlack[1]%10;
            x11.i=meBlack[2]/10;x11.j=meBlack[2]%10;x12.i=meBlack[3]/10;x12.j=meBlack[3]%10;
            x13.i=meBlack[4]/10;x13.j=meBlack[4]%10;x14.i=meBlack[5]/10;x14.j=meBlack[5]%10;
            x15.i=meBlack[6]/10;x15.j=meBlack[6]%10;x16.i=meBlack[7]/10;x16.j=meBlack[7]%10;
        }
        if(x1.i==9)x1.c=2;if(x2.i==9)x2.c=2;if(x3.i==9)x3.c=2;if(x4.i==9)x4.c=2;if(x5.i==9)x5.c=2;if(x6.i==9)x6.c=2;
        if(x7.i==9)x7.c=2;if(x8.i==9)x8.c=2;if(x9.i==9)x9.c=2;if(x10.i==9)x10.c=2;if(x11.i==9)x11.c=2;if(x12.i==9)x12.c=2;
        if(x13.i==9)x13.c=2;if(x14.i==9)x14.c=2;if(x15.i==9)x15.c=2;if(x16.i==9)x16.c=2;
    }

    static void memoryShow()
    {
        int i;
        System.out.print("{");
        for(i=0;i<16;i++)
            System.out.print(meWhite[i]+"  ");
        System.out.print("}");
        System.out.println();
        System.out.print("{");
        for(i=0;i<16;i++)
            System.out.print(meBlack[i]+"  ");
        System.out.print("}");
        System.out.println();
    }

    static void eliminationReverse(int p,int pos)
    {
        if(p==1)
        {
            int ind=index[ex-1];
            meWhite[ind]=pos;
        }
        else if(p==2)
        {
            int ind=index[ex-1];
            meBlack[ind]=pos;
        }
        ex--;
    }

    public static void main()
    {

        chess RW1=new chess(8,1,"♖",0,81);chess RW2=new chess(8,8,"♖",0,88);
        chess HW1=new chess(8,2,"♘",0,82);chess HW2=new chess(8,7,"♘",0,87);
        chess BW1=new chess(8,3,"♗",0,83);chess BW2=new chess(8,6,"♗",0,86);
        chess KW=new chess(8,5,"♔",0,85);chess QW=new chess(8,4,"♕",0,84);
        chess PW1=new chess(7,1,"♙",0,71);chess PW2=new chess(7,2,"♙",0,72);
        chess PW3=new chess(7,3,"♙",0,73);chess PW4=new chess(7,4,"♙",0,74);
        chess PW5=new chess(7,5,"♙",0,75);chess PW6=new chess(7,6,"♙",0,76);
        chess PW7=new chess(7,7,"♙",0,77);chess PW8=new chess(7,8,"♙",0,78);

        chess RB1=new chess(1,1,"♜",0,11);chess RB2=new chess(1,8,"♜",0,18);
        chess HB1=new chess(1,2,"♞",0,12);chess HB2=new chess(1,7,"♞",0,17);
        chess BB1=new chess(1,3,"♝",0,13);chess BB2=new chess(1,6,"♝",0,16);
        chess QB=new chess(1,4,"♛",0,14);chess KB=new chess(1,5,"♚",0,15);
        chess PB1=new chess(2,1,"♟",0,21);chess PB2=new chess(2,2,"♟",0,22);
        chess PB3=new chess(2,3,"♟",0,23);chess PB4=new chess(2,4,"♟",0,24);
        chess PB5=new chess(2,5,"♟",0,25);chess PB6=new chess(2,6,"♟",0,26);
        chess PB7=new chess(2,7,"♟",0,27);chess PB8=new chess(2,8,"♟",0,28);
        int resBit=0;
        int inp,ip,fp,meVar;
        boolean beta=false;
        String ch="";String sym;int kw=0,kb=0;
        Scanner sc=new Scanner(System.in);
        storeBoard();
        storeWhite(KW,QW,HW1,HW2,BW1,BW2,RW1,RW2,PW1,PW2,PW3,PW4,PW5,PW6,PW7,PW8);
        storeBlack(KB,QB,HB1,HB2,BB1,BB2,RB1,RB2,PB1,PB2,PB3,PB4,PB5,PB6,PB7,PB8);
        showBoard();
        while(true)
        {

            
            //showBoard();

            if(resBit%2==0)
            {
                System.out.println("White piece's chance. Enter initial and final cords:");
                inp=sc.nextInt();
                if(inp==0000)
                {
                    System.out.println("White offers  draw. To accept draw ,enter '0000'. To reject draw ,enter '8888'");
                    inp=sc.nextInt();
                    if(inp==0000)
                    {
                        System.out.println("Draw accepted. Match draw.....");
                        System.exit(0);
                    }
                    else if(inp==8888)
                    {
                        System.out.println("Draw rejected. Match continue....");
                        continue;
                    }
                }
            }
            else
            {
                System.out.println("Black piece's chance. Enter initial and final cords:");
                inp=sc.nextInt();
                if(inp==0000)
                {
                    System.out.println("Black offers  draw. To accept draw ,enter '0000'. To reject draw ,enter '8888'");
                    inp=sc.nextInt();
                    if(inp==0000)
                    {
                        System.out.println("Draw accepted. Match draw.....");
                        System.exit(0);
                    }
                    else if(inp==8888)
                    {
                        System.out.println("Draw rejected. Match continue....");
                        continue;
                    }
                }
            }
            ip=inp/100;//initial cords
            fp=inp%100;//final cords-
            ch=a[ip/10][ip%10];

            if(resBit%2==0)
            {
                for(meVar=0;meVar<16;meVar++)
                    if(meWhite[meVar]==ip)
                        break;
            }
            else
            {
                for(meVar=0;meVar<16;meVar++)
                    if(meBlack[meVar]==ip)
                        break;
            }

            switch(ch)
            {
                case "♖":
                    if(meVar==8)
                    {
                        beta=RookW(RW1,fp/10,fp%10);
                        if (beta==true)
                        {
                            RW1.i=fp/10;RW1.j=fp%10;
                            meWhite[meVar]=fp;
                            if((a[fp/10][fp%10]!="⬛"&&a[fp/10][fp%10]!="⬜")){
                                eleminate(resBit,fp);el=1;memoryUpdate(KW,QW,HW1,HW2,BW1,BW2,RW1,RW2,PW1,PW2,PW3,PW4,PW5,PW6,PW7,PW8,1);}
                        }
                    }
                    if(meVar==15)
                    {
                        beta=RookW(RW2,fp/10,fp%10);
                        if (beta==true)
                        {
                            RW2.i=fp/10;RW2.j=fp%10;
                            meWhite[meVar]=fp;
                            if((a[fp/10][fp%10]!="⬛"&&a[fp/10][fp%10]!="⬜")){
                                eleminate(resBit,fp);el=1;memoryUpdate(KW,QW,HW1,HW2,BW1,BW2,RW1,RW2,PW1,PW2,PW3,PW4,PW5,PW6,PW7,PW8,1);}
                        }
                    }
                    break;
                case "♜":
                    if(meVar==8)
                    {
                        beta=RookB(RB1,fp/10,fp%10);
                        if (beta==true)
                        {
                            RB1.i=fp/10;RB1.j=fp%10;
                            meBlack[meVar]=fp;
                            if((a[fp/10][fp%10]!="⬛"&&a[fp/10][fp%10]!="⬜")){
                                eleminate(resBit,fp);el=1;memoryUpdate(KB,QB,HB1,HB2,BB1,BB2,RB1,RB2,PB1,PB2,PB3,PB4,PB5,PB6,PB7,PB8,2);}
                        }
                    }
                    if(meVar==15)
                    {
                        beta=RookB(RB2,fp/10,fp%10);
                        if (beta==true)
                        {
                            RB2.i=fp/10;RB2.j=fp%10;
                            meBlack[meVar]=fp;
                            if((a[fp/10][fp%10]!="⬛"&&a[fp/10][fp%10]!="⬜")){
                                eleminate(resBit,fp);el=1;memoryUpdate(KB,QB,HB1,HB2,BB1,BB2,RB1,RB2,PB1,PB2,PB3,PB4,PB5,PB6,PB7,PB8,2);}
                        }
                    }
                    break;

                case "♘":
                    if(meVar==9)
                    {
                        beta=KnightW(HW1,fp/10,fp%10);
                        if (beta==true)
                        {
                            HW1.i=fp/10;HW1.j=fp%10;
                            meWhite[meVar]=fp;
                            if((a[fp/10][fp%10]!="⬛"&&a[fp/10][fp%10]!="⬜")){
                                eleminate(resBit,fp);el=1;memoryUpdate(KW,QW,HW1,HW2,BW1,BW2,RW1,RW2,PW1,PW2,PW3,PW4,PW5,PW6,PW7,PW8,1);}
                        }
                    }
                    if(meVar==14)
                    {
                        beta=KnightW(HW2,fp/10,fp%10);
                        if (beta==true)
                        {
                            HW2.i=fp/10;HW2.j=fp%10;
                            meWhite[meVar]=fp;
                            if((a[fp/10][fp%10]!="⬛"&&a[fp/10][fp%10]!="⬜")){
                                eleminate(resBit,fp);el=1;memoryUpdate(KW,QW,HW1,HW2,BW1,BW2,RW1,RW2,PW1,PW2,PW3,PW4,PW5,PW6,PW7,PW8,1);}
                        }
                    }
                    break;
                case "♞":
                    if(meVar==9)
                    {
                        beta=KnightB(HB1,fp/10,fp%10);
                        if (beta==true)
                        {
                            HB1.i=fp/10;HB1.j=fp%10;
                            meBlack[meVar]=fp;
                            if((a[fp/10][fp%10]!="⬛"&&a[fp/10][fp%10]!="⬜")){
                                eleminate(resBit,fp);el=1;memoryUpdate(KB,QB,HB1,HB2,BB1,BB2,RB1,RB2,PB1,PB2,PB3,PB4,PB5,PB6,PB7,PB8,2);}
                        }
                    }
                    if(meVar==14)
                    {
                        beta=KnightB(HB2,fp/10,fp%10);
                        if (beta==true)
                        {
                            HB2.i=fp/10;HB2.j=fp%10;
                            meBlack[meVar]=fp;
                            if((a[fp/10][fp%10]!="⬛"&&a[fp/10][fp%10]!="⬜")){
                                eleminate(resBit,fp);el=1;memoryUpdate(KB,QB,HB1,HB2,BB1,BB2,RB1,RB2,PB1,PB2,PB3,PB4,PB5,PB6,PB7,PB8,2);}
                        }
                    }
                    break;

                case "♗":
                    if(meVar==10)
                    {
                        beta=BishopW(BW1,fp/10,fp%10);
                        if (beta==true)
                        {
                            BW1.i=fp/10;BW1.j=fp%10;
                            meWhite[meVar]=fp;
                            if((a[fp/10][fp%10]!="⬛"&&a[fp/10][fp%10]!="⬜")){
                                eleminate(resBit,fp);el=1;memoryUpdate(KW,QW,HW1,HW2,BW1,BW2,RW1,RW2,PW1,PW2,PW3,PW4,PW5,PW6,PW7,PW8,1);}
                        }
                    }
                    if(meVar==13)
                    {
                        beta=BishopW(BW2,fp/10,fp%10);
                        if (beta==true)
                        {
                            BW2.i=fp/10;BW2.j=fp%10;
                            meWhite[meVar]=fp;
                            if((a[fp/10][fp%10]!="⬛"&&a[fp/10][fp%10]!="⬜")){
                                eleminate(resBit,fp);el=1;memoryUpdate(KW,QW,HW1,HW2,BW1,BW2,RW1,RW2,PW1,PW2,PW3,PW4,PW5,PW6,PW7,PW8,1);}
                        }
                    }
                    break;
                case "♝":
                    if(meVar==10)
                    {
                        beta=BishopB(BB1,fp/10,fp%10);
                        if (beta==true)
                        {
                            BB1.i=fp/10;BB1.j=fp%10;
                            meBlack[meVar]=fp;
                            if((a[fp/10][fp%10]!="⬛"&&a[fp/10][fp%10]!="⬜")){
                                eleminate(resBit,fp);el=1;memoryUpdate(KB,QB,HB1,HB2,BB1,BB2,RB1,RB2,PB1,PB2,PB3,PB4,PB5,PB6,PB7,PB8,2);}
                        }
                    }
                    if(meVar==13)
                    {
                        beta=BishopB(BB2,fp/10,fp%10);
                        if (beta==true)
                        {
                            BB2.i=fp/10;BB2.j=fp%10;
                            meBlack[meVar]=fp;
                            if((a[fp/10][fp%10]!="⬛"&&a[fp/10][fp%10]!="⬜")){
                                eleminate(resBit,fp);el=1;memoryUpdate(KB,QB,HB1,HB2,BB1,BB2,RB1,RB2,PB1,PB2,PB3,PB4,PB5,PB6,PB7,PB8,2);}
                        }
                    }
                    break;

                case "♔":
                    if(meVar==12)
                    {
                        beta=KingW(KW,fp/10,fp%10);
                        if (beta==true)
                        {
                            KW.i=fp/10;KW.j=fp%10;
                            meWhite[meVar]=fp;
                            if((a[fp/10][fp%10]!="⬛"&&a[fp/10][fp%10]!="⬜")){
                                eleminate(resBit,fp);el=1;memoryUpdate(KW,QW,HW1,HW2,BW1,BW2,RW1,RW2,PW1,PW2,PW3,PW4,PW5,PW6,PW7,PW8,1);}
                        }
                    }
                    break;
                case "♚":
                    if(meVar==12)
                    {
                        beta=KingB(KB,fp/10,fp%10);
                        if (beta==true)
                        {
                            KB.i=fp/10;KB.j=fp%10;
                            meBlack[meVar]=fp;
                            if((a[fp/10][fp%10]!="⬛"&&a[fp/10][fp%10]!="⬜")){
                                eleminate(resBit,fp);el=1;memoryUpdate(KB,QB,HB1,HB2,BB1,BB2,RB1,RB2,PB1,PB2,PB3,PB4,PB5,PB6,PB7,PB8,2);}
                        }
                    }
                    break;

                case "♕":
                    if(meVar==11)
                    {
                        beta=QueenW(QW,fp/10,fp%10);
                        if (beta==true)
                        {
                            QW.i=fp/10;QW.j=fp%10;
                            meWhite[meVar]=fp;
                            if((a[fp/10][fp%10]!="⬛"&&a[fp/10][fp%10]!="⬜")){
                                eleminate(resBit,fp);el=1;memoryUpdate(KW,QW,HW1,HW2,BW1,BW2,RW1,RW2,PW1,PW2,PW3,PW4,PW5,PW6,PW7,PW8,1);}
                        }
                    }
                    break;
                case "♛":
                    if(meVar==11)
                    {
                        beta=QueenB(QB,fp/10,fp%10);
                        if (beta==true)
                        {
                            QB.i=fp/10;QB.j=fp%10;
                            meBlack[meVar]=fp;
                            if((a[fp/10][fp%10]!="⬛"&&a[fp/10][fp%10]!="⬜")){
                                eleminate(resBit,fp);el=1;memoryUpdate(KB,QB,HB1,HB2,BB1,BB2,RB1,RB2,PB1,PB2,PB3,PB4,PB5,PB6,PB7,PB8,2);}
                        }
                    }
                    break;

                case "♙":
                    if(meVar==0)
                    {
                        beta=PawnW(PW1,fp/10,fp%10);
                        if (beta==true)
                        {
                            PW1.i=fp/10;PW1.j=fp%10;
                            meWhite[meVar]=fp;
                            if((a[fp/10][fp%10]!="⬛"&&a[fp/10][fp%10]!="⬜")){
                                eleminate(resBit,fp);el=1;memoryUpdate(KW,QW,HW1,HW2,BW1,BW2,RW1,RW2,PW1,PW2,PW3,PW4,PW5,PW6,PW7,PW8,1);}
                        }
                    }
                    else if(meVar==1)
                    {
                        beta=PawnW(PW2,fp/10,fp%10);
                        if (beta==true)
                        {
                            PW2.i=fp/10;PW2.j=fp%10;
                            meWhite[meVar]=fp;
                            if((a[fp/10][fp%10]!="⬛"&&a[fp/10][fp%10]!="⬜")){
                                eleminate(resBit,fp);el=1;memoryUpdate(KW,QW,HW1,HW2,BW1,BW2,RW1,RW2,PW1,PW2,PW3,PW4,PW5,PW6,PW7,PW8,1);}
                        }
                    }
                    else if(meVar==2)
                    {
                        beta=PawnW(PW3,fp/10,fp%10);
                        if (beta==true)
                        {
                            PW3.i=fp/10;PW3.j=fp%10;
                            meWhite[meVar]=fp;
                            if((a[fp/10][fp%10]!="⬛"&&a[fp/10][fp%10]!="⬜")){
                                eleminate(resBit,fp);el=1;memoryUpdate(KW,QW,HW1,HW2,BW1,BW2,RW1,RW2,PW1,PW2,PW3,PW4,PW5,PW6,PW7,PW8,1);}
                        }
                    }
                    else if(meVar==3)
                    {
                        beta=PawnW(PW4,fp/10,fp%10);
                        if (beta==true)
                        {
                            PW4.i=fp/10;PW4.j=fp%10;
                            meWhite[meVar]=fp;
                            if((a[fp/10][fp%10]!="⬛"&&a[fp/10][fp%10]!="⬜")){
                                eleminate(resBit,fp);el=1;memoryUpdate(KW,QW,HW1,HW2,BW1,BW2,RW1,RW2,PW1,PW2,PW3,PW4,PW5,PW6,PW7,PW8,1);}
                        }
                    }
                    else if(meVar==4)
                    {
                        beta=PawnW(PW5,fp/10,fp%10);
                        if (beta==true)
                        {
                            PW5.i=fp/10;PW5.j=fp%10;
                            meWhite[meVar]=fp;
                            if((a[fp/10][fp%10]!="⬛"&&a[fp/10][fp%10]!="⬜")){
                                eleminate(resBit,fp);el=1;memoryUpdate(KW,QW,HW1,HW2,BW1,BW2,RW1,RW2,PW1,PW2,PW3,PW4,PW5,PW6,PW7,PW8,1);}
                        }
                    }
                    else if(meVar==5)
                    {
                        beta=PawnW(PW6,fp/10,fp%10);
                        if (beta==true)
                        {
                            PW6.i=fp/10;PW6.j=fp%10;
                            meWhite[meVar]=fp;
                            if((a[fp/10][fp%10]!="⬛"&&a[fp/10][fp%10]!="⬜")){
                                eleminate(resBit,fp);el=1;memoryUpdate(KW,QW,HW1,HW2,BW1,BW2,RW1,RW2,PW1,PW2,PW3,PW4,PW5,PW6,PW7,PW8,1);}
                        }
                    }
                    else if(meVar==6)
                    {
                        beta=PawnW(PW7,fp/10,fp%10);
                        if (beta==true)
                        {
                            PW7.i=fp/10;PW7.j=fp%10;
                            meWhite[meVar]=fp;
                            if((a[fp/10][fp%10]!="⬛"&&a[fp/10][fp%10]!="⬜")){
                                eleminate(resBit,fp);el=1;memoryUpdate(KW,QW,HW1,HW2,BW1,BW2,RW1,RW2,PW1,PW2,PW3,PW4,PW5,PW6,PW7,PW8,1);}
                        }
                    }
                    else if(meVar==7)
                    {
                        beta=PawnW(PW8,fp/10,fp%10);
                        if (beta==true)
                        {
                            PW8.i=fp/10;PW8.j=fp%10;
                            meWhite[meVar]=fp;
                            if((a[fp/10][fp%10]!="⬛"&&a[fp/10][fp%10]!="⬜")){
                                eleminate(resBit,fp);el=1;memoryUpdate(KW,QW,HW1,HW2,BW1,BW2,RW1,RW2,PW1,PW2,PW3,PW4,PW5,PW6,PW7,PW8,1);}
                        }
                    }
                    break;
                case "♟":
                    if(meVar==0)
                    {
                        beta=PawnB(PB1,fp/10,fp%10);
                        if (beta==true)
                        {
                            PB1.i=fp/10;PB1.j=fp%10;
                            meBlack[meVar]=fp;
                            if((a[fp/10][fp%10]!="⬛"&&a[fp/10][fp%10]!="⬜")){
                                eleminate(resBit,fp);el=1;memoryUpdate(KB,QB,HB1,HB2,BB1,BB2,RB1,RB2,PB1,PB2,PB3,PB4,PB5,PB6,PB7,PB8,2);}
                        }
                    }
                    else if(meVar==1)
                    {
                        beta=PawnB(PB2,fp/10,fp%10);
                        if (beta==true)
                        {
                            PB2.i=fp/10;PB2.j=fp%10;
                            meBlack[meVar]=fp;
                            if((a[fp/10][fp%10]!="⬛"&&a[fp/10][fp%10]!="⬜")){
                                eleminate(resBit,fp);el=1;memoryUpdate(KB,QB,HB1,HB2,BB1,BB2,RB1,RB2,PB1,PB2,PB3,PB4,PB5,PB6,PB7,PB8,2);}
                        }
                    }
                    else if(meVar==2)
                    {
                        beta=PawnB(PB3,fp/10,fp%10);
                        if (beta==true)
                        {
                            PB3.i=fp/10;PB3.j=fp%10;
                            meBlack[meVar]=fp;
                            if((a[fp/10][fp%10]!="⬛"&&a[fp/10][fp%10]!="⬜")){
                                eleminate(resBit,fp);el=1;memoryUpdate(KB,QB,HB1,HB2,BB1,BB2,RB1,RB2,PB1,PB2,PB3,PB4,PB5,PB6,PB7,PB8,2);}
                        }
                    }
                    else if(meVar==3)
                    {
                        beta=PawnB(PB4,fp/10,fp%10);
                        if (beta==true)
                        {
                            PB4.i=fp/10;PB4.j=fp%10;
                            meBlack[meVar]=fp;
                            if((a[fp/10][fp%10]!="⬛"&&a[fp/10][fp%10]!="⬜")){
                                eleminate(resBit,fp);el=1;memoryUpdate(KB,QB,HB1,HB2,BB1,BB2,RB1,RB2,PB1,PB2,PB3,PB4,PB5,PB6,PB7,PB8,2);}
                        }
                    }
                    else if(meVar==4)
                    {
                        beta=PawnB(PB5,fp/10,fp%10);
                        if (beta==true)
                        {
                            PB5.i=fp/10;PB5.j=fp%10;
                            meBlack[meVar]=fp;
                            if((a[fp/10][fp%10]!="⬛"&&a[fp/10][fp%10]!="⬜")){
                                eleminate(resBit,fp);el=1;memoryUpdate(KB,QB,HB1,HB2,BB1,BB2,RB1,RB2,PB1,PB2,PB3,PB4,PB5,PB6,PB7,PB8,2);}
                        }
                    }
                    else if(meVar==5)
                    {
                        beta=PawnB(PB6,fp/10,fp%10);
                        if (beta==true)
                        {
                            PB6.i=fp/10;PB6.j=fp%10;
                            meBlack[meVar]=fp;
                            if((a[fp/10][fp%10]!="⬛"&&a[fp/10][fp%10]!="⬜")){
                                eleminate(resBit,fp);el=1;memoryUpdate(KB,QB,HB1,HB2,BB1,BB2,RB1,RB2,PB1,PB2,PB3,PB4,PB5,PB6,PB7,PB8,2);}
                        }
                    }
                    else if(meVar==6)
                    {
                        beta=PawnB(PB7,fp/10,fp%10);
                        if (beta==true)
                        {
                            PB7.i=fp/10;PB7.j=fp%10;
                            meBlack[meVar]=fp;
                            if((a[fp/10][fp%10]!="⬛"&&a[fp/10][fp%10]!="⬜")){
                                eleminate(resBit,fp);el=1;memoryUpdate(KB,QB,HB1,HB2,BB1,BB2,RB1,RB2,PB1,PB2,PB3,PB4,PB5,PB6,PB7,PB8,2);}
                        }
                    }
                    else if(meVar==7)
                    {
                        beta=PawnB(PB8,fp/10,fp%10);
                        if (beta==true)
                        {
                            PB8.i=fp/10;PB8.j=fp%10;
                            meBlack[meVar]=fp;
                            if((a[fp/10][fp%10]!="⬛"&&a[fp/10][fp%10]!="⬜")){
                                eleminate(resBit,fp);el=1;memoryUpdate(KB,QB,HB1,HB2,BB1,BB2,RB1,RB2,PB1,PB2,PB3,PB4,PB5,PB6,PB7,PB8,2);}
                        }
                    }
                    break;
            }
            Update(KW,QW,HW1,HW2,BW1,BW2,RW1,RW2,PW1,PW2,PW3,PW4,PW5,PW6,PW7,PW8,1);
            Update(KB,QB,HB1,HB2,BB1,BB2,RB1,RB2,PB1,PB2,PB3,PB4,PB5,PB6,PB7,PB8,2);
            memoryUpdate(KW,QW,HW1,HW2,BW1,BW2,RW1,RW2,PW1,PW2,PW3,PW4,PW5,PW6,PW7,PW8,1);
            memoryUpdate(KB,QB,HB1,HB2,BB1,BB2,RB1,RB2,PB1,PB2,PB3,PB4,PB5,PB6,PB7,PB8,2);
            storeWhite(KW,QW,HW1,HW2,BW1,BW2,RW1,RW2,PW1,PW2,PW3,PW4,PW5,PW6,PW7,PW8);
            storeBlack(KB,QB,HB1,HB2,BB1,BB2,RB1,RB2,PB1,PB2,PB3,PB4,PB5,PB6,PB7,PB8);
            /*System.out.println("Beta: "+beta);
            System.out.println("el: "+el);
            System.out.println("Memory: ");
            memoryShow();*/
            if(beta==true)
            {
                if(kb==0&&kw==0)
                {

                    if(KingCheckBlack(KW,QW,HW1,HW2,BW1,BW2,RW1,RW2,PW1,PW2,PW3,PW4,PW5,PW6,PW7,PW8,KB))
                        kb=1;
                    if(KingCheckWhite(KB,QB,HB1,HB2,BB1,BB2,RB1,RB2,PB1,PB2,PB3,PB4,PB5,PB6,PB7,PB8,KW))
                        kw=1;
                    if(kb==1&&kw==1)
                    {
                        System.out.println("------------------------------------------------------");
                        if(resBit%2==0)
                        {
                            if(ch=="♙"&&meVar==0){
                                reverse(PW1,meVar,ip,1);
                                if(el==1)
                                    eliminationReverse(2,fp);el=0;}
                            if(ch=="♙"&&meVar==1){
                                reverse(PW2,meVar,ip,1);
                                if(el==1)
                                    eliminationReverse(2,fp);el=0;}
                            if(ch=="♙"&&meVar==2){
                                reverse(PW3,meVar,ip,1);
                                if(el==1)
                                    eliminationReverse(2,fp);el=0;}
                            if(ch=="♙"&&meVar==3){
                                reverse(PW4,meVar,ip,1);
                                if(el==1)
                                    eliminationReverse(2,fp);el=0;}
                            if(ch=="♙"&&meVar==4){
                                reverse(PW5,meVar,ip,1);
                                if(el==1)
                                    eliminationReverse(2,fp);el=0;}
                            if(ch=="♙"&&meVar==5){
                                reverse(PW6,meVar,ip,1);
                                if(el==1)
                                    eliminationReverse(2,fp);el=0;}
                            if(ch=="♙"&&meVar==6){
                                reverse(PW7,meVar,ip,1);
                                if(el==1)
                                    eliminationReverse(2,fp);el=0;}
                            if(ch=="♙"&&meVar==7){
                                reverse(PW8,meVar,ip,1);
                                if(el==1)
                                    eliminationReverse(2,fp);el=0;}
                            if(ch=="♖"&&meVar==8){
                                reverse(RW1,meVar,ip,1);
                                if(el==1)
                                    eliminationReverse(2,fp);el=0;}
                            if(ch=="♘"&&meVar==9){
                                reverse(HW1,meVar,ip,1);
                                if(el==1)
                                    eliminationReverse(2,fp);el=0;}
                            if(ch=="♗"&&meVar==10){
                                reverse(BW1,meVar,ip,1);
                                if(el==1)
                                    eliminationReverse(2,fp);el=0;}
                            if(ch=="♕"&&meVar==11){
                                reverse(QW,meVar,ip,1);
                                if(el==1)
                                    eliminationReverse(2,fp);el=0;}
                            if(ch=="♗"&&meVar==13){
                                reverse(BW2,meVar,ip,1);
                                if(el==1)
                                    eliminationReverse(2,fp);el=0;}
                            if(ch=="♘"&&meVar==14){
                                reverse(HW2,meVar,ip,1);
                                if(el==1)
                                    eliminationReverse(2,fp);el=0;}
                            if(ch=="♖"&&meVar==15){
                                reverse(RW2,meVar,ip,1);
                                if(el==1)
                                    eliminationReverse(2,fp);el=0;}
                        }
                        else
                        {
                            if(ch=="♟"&&meVar==0){
                                reverse(PB1,meVar,ip,2);
                                if(el==1)
                                    eliminationReverse(1,fp);el=0;}
                            if(ch=="♟"&&meVar==1){
                                reverse(PB2,meVar,ip,2);
                                if(el==1)
                                    eliminationReverse(1,fp);el=0;}
                            if(ch=="♟"&&meVar==2){
                                reverse(PB3,meVar,ip,2);
                                if(el==1)
                                    eliminationReverse(1,fp);el=0;}
                            if(ch=="♟"&&meVar==3){
                                reverse(PB4,meVar,ip,2);
                                if(el==1)
                                    eliminationReverse(1,fp);el=0;}
                            if(ch=="♟"&&meVar==4){
                                reverse(PB5,meVar,ip,2);
                                if(el==1)
                                    eliminationReverse(1,fp);el=0;}
                            if(ch=="♟"&&meVar==5){
                                reverse(PB6,meVar,ip,2);
                                if(el==1)
                                    eliminationReverse(1,fp);el=0;}
                            if(ch=="♟"&&meVar==6){
                                reverse(PB7,meVar,ip,2);
                                if(el==1)
                                    eliminationReverse(1,fp);el=0;}
                            if(ch=="♟"&&meVar==7){
                                reverse(PB8,meVar,ip,2);
                                if(el==1)
                                    eliminationReverse(1,fp);el=0;}
                            if(ch=="♜"&&meVar==8){
                                reverse(RB1,meVar,ip,2);
                                if(el==1)
                                    eliminationReverse(1,fp);el=0;}
                            if(ch=="♞"&&meVar==9){
                                reverse(HB1,meVar,ip,2);
                                if(el==1)
                                    eliminationReverse(1,fp);el=0;}
                            if(ch=="♝"&&meVar==10){
                                reverse(BB1,meVar,ip,2);
                                if(el==1)
                                    eliminationReverse(1,fp);el=0;}
                            if(ch=="♛"&&meVar==11){
                                reverse(QB,meVar,ip,2);
                                if(el==1)
                                    eliminationReverse(1,fp);el=0;}
                            if(ch=="♝"&&meVar==13){
                                reverse(BB2,meVar,ip,2);
                                if(el==1)
                                    eliminationReverse(1,fp);el=0;}
                            if(ch=="♞"&&meVar==14){
                                reverse(HB2,meVar,ip,2);
                                if(el==1)
                                    eliminationReverse(1,fp);el=0;}
                            if(ch=="♜"&&meVar==15){
                                reverse(RB2,meVar,ip,2);
                                if(el==1)
                                    eliminationReverse(1,fp);el=0;}
                        }
                        //showBoard();
                        System.out.println("Invalid move..");
                        kb=0;kw=0;continue;
                    }
                    //showBoard();
                    if(kb==1)
                        System.out.println("Black King in check.. Save your king!");
                    else if(kw==1)
                        System.out.println("White King in check.. Save your king!");
                    resBit++;
                }
                else if(kb==0&&kw==1)
                {
                    if(KingCheckWhite(KB,QB,HB1,HB2,BB1,BB2,RB1,RB2,PB1,PB2,PB3,PB4,PB5,PB6,PB7,PB8,KW)) 
                    {
                        if(ch=="♙"&&meVar==0){
                            reverse(PW1,meVar,ip,1);
                            if(el==1)
                                eliminationReverse(2,fp);el=0;}
                        if(ch=="♙"&&meVar==1){
                            reverse(PW2,meVar,ip,1);
                            if(el==1)
                                eliminationReverse(2,fp);el=0;}
                        if(ch=="♙"&&meVar==2){
                            reverse(PW3,meVar,ip,1);
                            if(el==1)
                                eliminationReverse(2,fp);el=0;}
                        if(ch=="♙"&&meVar==3){
                            reverse(PW4,meVar,ip,1);
                            if(el==1)
                                eliminationReverse(2,fp);el=0;}
                        if(ch=="♙"&&meVar==4){
                            reverse(PW5,meVar,ip,1);
                            if(el==1)
                                eliminationReverse(2,fp);el=0;}
                        if(ch=="♙"&&meVar==5){
                            reverse(PW6,meVar,ip,1);
                            if(el==1)
                                eliminationReverse(2,fp);el=0;}
                        if(ch=="♙"&&meVar==6){
                            reverse(PW7,meVar,ip,1);
                            if(el==1)
                                eliminationReverse(2,fp);el=0;}
                        if(ch=="♙"&&meVar==7){
                            reverse(PW8,meVar,ip,1);
                            if(el==1)
                                eliminationReverse(2,fp);el=0;}
                        if(ch=="♖"&&meVar==8){
                            reverse(RW1,meVar,ip,1);
                            if(el==1)
                                eliminationReverse(2,fp);el=0;}
                        if(ch=="♘"&&meVar==9){
                            reverse(HW1,meVar,ip,1);
                            if(el==1)
                                eliminationReverse(2,fp);el=0;}
                        if(ch=="♗"&&meVar==10){
                            reverse(BW1,meVar,ip,1);
                            if(el==1)
                                eliminationReverse(2,fp);el=0;}
                        if(ch=="♕"&&meVar==11){
                            reverse(QW,meVar,ip,1);
                            if(el==1)
                                eliminationReverse(2,fp);el=0;}
                        if(ch=="♗"&&meVar==13){
                            reverse(BW2,meVar,ip,1);
                            if(el==1)
                                eliminationReverse(2,fp);el=0;}
                        if(ch=="♘"&&meVar==14){
                            reverse(HW2,meVar,ip,1);
                            if(el==1)
                                eliminationReverse(2,fp);el=0;}
                        if(ch=="♖"&&meVar==15){
                            reverse(RW2,meVar,ip,1);
                            if(el==1)
                                eliminationReverse(2,fp);el=0;}
                        //showBoard();
                        System.out.println("Invalid move..");
                        continue;
                    }
                    else
                    {
                        kw=0;//showBoard();
                        if(KingCheckBlack(KW,QW,HW1,HW2,BW1,BW2,RW1,RW2,PW1,PW2,PW3,PW4,PW5,PW6,PW7,PW8,KB)) 
                        {
                            kb=1;
                            System.out.println("Black King in check... Save your King!!");
                        }
                        resBit++;
                    }
                }
                else if(kb==1&&kw==0)
                {
                    if(KingCheckBlack(KW,QW,HW1,HW2,BW1,BW2,RW1,RW2,PW1,PW2,PW3,PW4,PW5,PW6,PW7,PW8,KB)) 
                    {
                        if(ch=="♟"&&meVar==0){
                            reverse(PB1,meVar,ip,2);
                            if(el==1)
                                eliminationReverse(1,fp);el=0;}
                        if(ch=="♟"&&meVar==1){
                            reverse(PB2,meVar,ip,2);
                            if(el==1)
                                eliminationReverse(1,fp);el=0;}
                        if(ch=="♟"&&meVar==2){
                            reverse(PB3,meVar,ip,2);
                            if(el==1)
                                eliminationReverse(1,fp);el=0;}
                        if(ch=="♟"&&meVar==3){
                            reverse(PB4,meVar,ip,2);
                            if(el==1)
                                eliminationReverse(1,fp);el=0;}
                        if(ch=="♟"&&meVar==4){
                            reverse(PB5,meVar,ip,2);
                            if(el==1)
                                eliminationReverse(1,fp);el=0;}
                        if(ch=="♟"&&meVar==5){
                            reverse(PB6,meVar,ip,2);
                            if(el==1)
                                eliminationReverse(1,fp);el=0;}
                        if(ch=="♟"&&meVar==6){
                            reverse(PB7,meVar,ip,2);
                            if(el==1)
                                eliminationReverse(1,fp);el=0;}
                        if(ch=="♟"&&meVar==7){
                            reverse(PB8,meVar,ip,2);
                            if(el==1)
                                eliminationReverse(1,fp);el=0;}
                        if(ch=="♜"&&meVar==8){
                            reverse(RB1,meVar,ip,2);
                            if(el==1)
                                eliminationReverse(1,fp);el=0;}
                        if(ch=="♞"&&meVar==9){
                            reverse(HB1,meVar,ip,2);
                            if(el==1)
                                eliminationReverse(1,fp);el=0;}
                        if(ch=="♝"&&meVar==10){
                            reverse(BB1,meVar,ip,2);
                            if(el==1)
                                eliminationReverse(1,fp);el=0;}
                        if(ch=="♛"&&meVar==11){
                            reverse(QB,meVar,ip,2);
                            if(el==1)
                                eliminationReverse(1,fp);el=0;}
                        if(ch=="♝"&&meVar==13){
                            reverse(BB2,meVar,ip,2);
                            if(el==1)
                                eliminationReverse(1,fp);el=0;}
                        if(ch=="♞"&&meVar==14){
                            reverse(HB2,meVar,ip,2);
                            if(el==1)
                                eliminationReverse(1,fp);el=0;}
                        if(ch=="♜"&&meVar==15){
                            reverse(RB2,meVar,ip,2);
                            if(el==1)
                                eliminationReverse(1,fp);el=0;}
                        //showBoard();
                        System.out.println("Invalid move..");
                        continue;
                    }
                    else
                    {
                        kb=0;//showBoard();
                        if(KingCheckWhite(KB,QB,HB1,HB2,BB1,BB2,RB1,RB2,PB1,PB2,PB3,PB4,PB5,PB6,PB7,PB8,KW))
                        {
                            kw=1;
                            System.out.println("White King in check... Save your King!!");
                        }
                        resBit++;
                    }
                }
            }
            else
                System.out.println("Invalid Move");
            storeBoard();
            memoryUpdate(KW,QW,HW1,HW2,BW1,BW2,RW1,RW2,PW1,PW2,PW3,PW4,PW5,PW6,PW7,PW8,1);
            memoryUpdate(KB,QB,HB1,HB2,BB1,BB2,RB1,RB2,PB1,PB2,PB3,PB4,PB5,PB6,PB7,PB8,2);
            storeWhite(KW,QW,HW1,HW2,BW1,BW2,RW1,RW2,PW1,PW2,PW3,PW4,PW5,PW6,PW7,PW8);
            storeBlack(KB,QB,HB1,HB2,BB1,BB2,RB1,RB2,PB1,PB2,PB3,PB4,PB5,PB6,PB7,PB8);
            showBoard();el=0;
        }
    }
}