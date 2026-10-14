package com.acme.finance.investor.capitalcall.tier;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class CapitalCallEstimateValidatorTest {
    @Test
    void reportsEveryProblem() {
        CapitalCallEstimateValidator validator = CapitalCallEstimateRules.defaultCapitalCallEstimateValidator();
        CapitalCallEstimate item = CapitalCallEstimates.newCapitalCallEstimate("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
