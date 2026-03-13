//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
fun main() {
    fun uservalidation(name:String?, age: String?, email:String?, mobileno:String?){
        var disname=name?.trim()?:"Greetings";
        var dage=age?.toInt()?:12;
        var demail=email?.lowercase()?:"Email";
        var dmobileno=mobileno?.trim()?:"Mobile";
        println(disname+" "+dage+" "+demail+" "+dmobileno);
    }
    uservalidation(
        name="Dhanusri",
        age="123",
        email="dhanu@gmail.com",
        mobileno="9629142271"
    )
    uservalidation(
        name=null,
        age=null,
        email=null,
        mobileno="9629142271"
    )

}