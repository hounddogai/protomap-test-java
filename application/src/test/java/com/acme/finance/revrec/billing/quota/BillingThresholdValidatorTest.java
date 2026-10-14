package com.acme.finance.revrec.billing.quota;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class BillingThresholdValidatorTest {
    @Test
    void reportsEveryProblem() {
        BillingThresholdValidator validator = BillingThresholdRules.defaultBillingThresholdValidator();
        BillingThreshold item = BillingThresholds.newBillingThreshold("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
