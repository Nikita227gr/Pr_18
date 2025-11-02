package z5.validators;

import z5.exceptions.ValidateException;
import z5.exceptions.ValidateNameException;
import z5.exceptions.ValidatePasswordException;

public class NameValidator implements Validator{
    @Override
    public void validate(String value) throws ValidateException {
        if (value.isBlank()) {
            throw new ValidatePasswordException("Пароль должен содержать буквы и цифры");
        }
    }
}
