package z5.validators;

import z5.exceptions.ValidateException;

public interface Validator {
    void validate(String value) throws ValidateException;
}
