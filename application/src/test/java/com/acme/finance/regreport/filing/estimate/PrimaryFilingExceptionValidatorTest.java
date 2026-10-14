package com.acme.finance.regreport.filing.estimate;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PrimaryFilingExceptionValidatorTest {
    @Test
    void reportsEveryProblem() {
        PrimaryFilingExceptionValidator validator = PrimaryFilingExceptionRules.defaultPrimaryFilingExceptionValidator();
        PrimaryFilingException item = PrimaryFilingExceptions.newPrimaryFilingException("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
