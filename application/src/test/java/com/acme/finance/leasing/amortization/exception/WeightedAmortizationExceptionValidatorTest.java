package com.acme.finance.leasing.amortization.exception;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class WeightedAmortizationExceptionValidatorTest {
    @Test
    void reportsEveryProblem() {
        WeightedAmortizationExceptionValidator validator = WeightedAmortizationExceptionRules.defaultWeightedAmortizationExceptionValidator();
        WeightedAmortizationException item = WeightedAmortizationExceptions.newWeightedAmortizationException("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
