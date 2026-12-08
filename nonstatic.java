class StNonst{
public static void main(String args[]){

staticF();
StNonst obj=new StNonst();
obj nonStaticF();

}

static void staticF(){
System.out.println("this is static function.\n this is also  call without object");
}

void nonStaticF(){
System.out.println("this is non static function .\n this is not call without object.");
}

}
