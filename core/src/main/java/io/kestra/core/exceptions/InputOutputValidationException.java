package io.kestra.core.exceptions;

import io.kestra.core.models.flows.Data;
import io.kestra.core.models.flows.Input;
import io.kestra.core.models.flows.Output;

/**
 * Exception that can be thrown when Inputs/Outputs have validation problems.
 */
public class InputOutputValidationException extends KestraRuntimeException {
    public InputOutputValidationException(String message) {
        super(message);
    }
    public static InputOutputValidationException of( String message, Input<?> input){
        String inputOutputMessage = "Invalid value for input" + " `" + input.getId() + "`. Cause: " + message;
        return new InputOutputValidationException(inputOutputMessage);
    }
    public static InputOutputValidationException of( String message, Output output){
        String inputOutputMessage = "Invalid value for output" + " `" + output.getId() + "`. Cause: " + message;
        return new InputOutputValidationException(inputOutputMessage);
    }
    public static InputOutputValidationException of(String message){
        return new InputOutputValidationException(message);
    }


}
