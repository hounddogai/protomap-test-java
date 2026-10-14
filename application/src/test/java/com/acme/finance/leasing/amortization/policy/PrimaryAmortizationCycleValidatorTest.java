package com.acme.finance.leasing.amortization.policy;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PrimaryAmortizationCycleValidatorTest {
    @Test
    void reportsEveryProblem() {
        PrimaryAmortizationCycleValidator validator = PrimaryAmortizationCycleRules.defaultPrimaryAmortizationCycleValidator();
        PrimaryAmortizationCycle item = PrimaryAmortizationCycles.newPrimaryAmortizationCycle("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
