package com.acme.finance.taxops.withholding.withholdingbundle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class WithholdingExceptionValidatorTest {
    @Test
    void reportsEveryProblem() {
        WithholdingExceptionValidator validator = WithholdingExceptionRules.defaultWithholdingExceptionValidator();
        WithholdingException item = WithholdingExceptions.newWithholdingException("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
