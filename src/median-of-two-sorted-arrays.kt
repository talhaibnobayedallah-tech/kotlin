class solution{
    fun findmediansortedarray(arr1 : IntArray , arr2 : IntArray) : Double{
        val total : IntArray = arr1 + arr2;
        total.sort();
        val totalSize : Int = total.size;

        if (totalSize % 2 == 1) {return total[(totalSize / 2.0).toInt()].toDouble();}
        else{ return (total[(totalSize / 2.0).toInt()] + total[(totalSize-1 / 2).toInt()]).toDouble() ;}

    }
}

fun main (){
    val test = solution();
    val arr1 : IntArray = intArrayOf(1,3);
    val arr2 : IntArray = intArrayOf(2);
    print(test.findmediansortedarray(arr1,arr2));


}