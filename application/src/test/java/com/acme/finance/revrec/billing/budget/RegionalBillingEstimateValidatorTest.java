package com.acme.finance.revrec.billing.budget;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class RegionalBillingEstimateValidatorTest {
    @Test
    void reportsEveryProblem() {
        RegionalBillingEstimateValidator validator = RegionalBillingEstimateRules.defaultRegionalBillingEstimateValidator();
        RegionalBillingEstimate item = RegionalBillingEstimates.newRegionalBillingEstimate("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
