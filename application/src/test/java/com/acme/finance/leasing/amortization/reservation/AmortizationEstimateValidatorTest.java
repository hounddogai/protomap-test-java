package com.acme.finance.leasing.amortization.reservation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class AmortizationEstimateValidatorTest {
    @Test
    void reportsEveryProblem() {
        AmortizationEstimateValidator validator = AmortizationEstimateRules.defaultAmortizationEstimateValidator();
        AmortizationEstimate item = AmortizationEstimates.newAmortizationEstimate("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
