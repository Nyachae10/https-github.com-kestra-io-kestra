package io.kestra.core.exceptions;

import io.kestra.core.models.flows.Data;
import io.kestra.core.models.flows.Output;

/**
 * Exception that can be thrown when Inputs/Outputs have validation problems.
 */
public class InputOutputValidationException extends KestraRuntimeException {
    public InputOutputValidationException(String message) {
        super(message);
    }

    public static InputOutputValidationException of( String message, Data data){
        String inputOutputMessage = "Invalid value for " + (data instanceof Output ? "output" : "input") + " `" + data.getId() + "`. Cause: " + message;
        return new InputOutputValidationException(inputOutputMessage);
    }
    public static InputOutputValidationException of(String message){
        return new InputOutputValidationException(message);
    }

}
