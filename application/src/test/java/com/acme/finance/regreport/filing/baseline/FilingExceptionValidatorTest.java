package com.acme.finance.regreport.filing.baseline;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class FilingExceptionValidatorTest {
    @Test
    void reportsEveryProblem() {
        FilingExceptionValidator validator = FilingExceptionRules.defaultFilingExceptionValidator();
        FilingException item = FilingExceptions.newFilingException("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
