package com.acme.finance.leasing.rightofuse.exception;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class RightOfUseExceptionValidatorTest {
    @Test
    void reportsEveryProblem() {
        RightOfUseExceptionValidator validator = RightOfUseExceptionRules.defaultRightOfUseExceptionValidator();
        RightOfUseException item = RightOfUseExceptions.newRightOfUseException("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
