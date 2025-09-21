fun main() {
    //1
    print("Введите ваш уровень: ")
    val level = readln().toInt()
    if (level < 10) {
        println("Новичок! Вы получаете +10 HP.")
    } else if (level in 10..50) {
        println("Опытный! Вы получаете +30 HP.")
    } else {
        println("Легенда! Вы получаете +100 HP.")
    };
    println()
    //2
    print("Введите ваш возраст: ")
    val age = readln().toInt()
    if (age < 12) {
        println("Вы ребёнок")
    } else if (age in 12..17) {
        println("Вы подросток")
    } else {
        println("Вы взрослый")
    };
    println()
    //3
    print("Введите число от 1 до 100: ")
    val number = readln().toInt()
    if (number in 10..50){
        println("Число входит в диапазон от 10 до 50 включительно")
    }
    else{
        println("Число не входит в диапазон от 10 до 50 включительно")
    }
    println()
    //4
    print("Введите один символ: ")
    val symbol= readln()
    when {
        symbol[0] in '0'..'9' -> println("Цифра")
        symbol[0] in 'a'..'z' || symbol[0] in 'A'..'Z' -> println("Латинская буква")
        symbol[0] == ' ' -> println("Пробел")
        else -> println("Специальный символ")
    }
    println()
    //5
    repeat(times = 10){ i ->
        println("5 x ${i+1} = ${5*(i+1)} ")
    }
    println()
    //6
    val films = listOf("1+1","Джентельмены","Гладиатор","Начало","Леон")
    for (i in films){
        println("$i - длина названия: ${i.length}")
    }
    println()
    //7
    print("Ваше имя: ")
    val name = readln()
    print("Ваш возраст: ")
    val age1 = readln().toInt()
    print("Ваш любимый цвет: ")
    val color = readln()
    println("Привет, $name! Тебе $age1 год, и ты любишь $color.")
}