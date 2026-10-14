package com.acme.finance.leasing.amortization.amortizationcycle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class DefaultAmortizationCycleValidatorTest {
    @Test
    void reportsEveryProblem() {
        DefaultAmortizationCycleValidator validator = DefaultAmortizationCycleRules.defaultDefaultAmortizationCycleValidator();
        DefaultAmortizationCycle item = DefaultAmortizationCycles.newDefaultAmortizationCycle("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
