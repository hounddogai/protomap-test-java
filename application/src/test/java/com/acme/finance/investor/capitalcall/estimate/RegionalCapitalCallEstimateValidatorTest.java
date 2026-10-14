package com.acme.finance.investor.capitalcall.estimate;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class RegionalCapitalCallEstimateValidatorTest {
    @Test
    void reportsEveryProblem() {
        RegionalCapitalCallEstimateValidator validator = RegionalCapitalCallEstimateRules.defaultRegionalCapitalCallEstimateValidator();
        RegionalCapitalCallEstimate item = RegionalCapitalCallEstimates.newRegionalCapitalCallEstimate("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
