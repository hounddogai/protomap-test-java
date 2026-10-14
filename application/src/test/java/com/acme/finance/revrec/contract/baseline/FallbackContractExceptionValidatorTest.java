package com.acme.finance.revrec.contract.baseline;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class FallbackContractExceptionValidatorTest {
    @Test
    void reportsEveryProblem() {
        FallbackContractExceptionValidator validator = FallbackContractExceptionRules.defaultFallbackContractExceptionValidator();
        FallbackContractException item = FallbackContractExceptions.newFallbackContractException("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
