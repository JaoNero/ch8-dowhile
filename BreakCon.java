void main(){
    for (int i = 0; i <10; i++){
        if (i == 5){
            IO.println("พบเลข 5 แล้ว หยุด+");
            break;

        }
        IO.println("i = "+i);
    }
    IO.println("..............................");
    
    for (int i = 1; i <=10; i++){
        if (i % 2 == 0){
            continue;

        }
        IO.println(i);
    }
}