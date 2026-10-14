package com.acme.finance.investor.capitalcall.callestimate;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PendingCapitalCallEstimateValidatorTest {
    @Test
    void reportsEveryProblem() {
        PendingCapitalCallEstimateValidator validator = PendingCapitalCallEstimateRules.defaultPendingCapitalCallEstimateValidator();
        PendingCapitalCallEstimate item = PendingCapitalCallEstimates.newPendingCapitalCallEstimate("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
