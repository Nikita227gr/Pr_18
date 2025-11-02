package z2;

// допишите код UserInputException
class UserInputException extends Exception{
        UserInputException(){
            super();
        }

        UserInputException(String str){
            super(str);
        }
}
public class Practicum {
    public static void main(final String[] args) {
        final UserInputException userInputException = new UserInputException("Ошибка ввода!");
        System.out.println(userInputException.getMessage());
    }
}


