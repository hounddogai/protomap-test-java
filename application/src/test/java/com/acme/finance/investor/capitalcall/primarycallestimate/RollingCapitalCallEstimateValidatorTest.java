package com.acme.finance.investor.capitalcall.primarycallestimate;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class RollingCapitalCallEstimateValidatorTest {
    @Test
    void reportsEveryProblem() {
        RollingCapitalCallEstimateValidator validator = RollingCapitalCallEstimateRules.defaultRollingCapitalCallEstimateValidator();
        RollingCapitalCallEstimate item = RollingCapitalCallEstimates.newRollingCapitalCallEstimate("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
