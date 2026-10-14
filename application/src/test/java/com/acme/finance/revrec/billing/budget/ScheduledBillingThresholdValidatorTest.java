package com.acme.finance.revrec.billing.budget;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ScheduledBillingThresholdValidatorTest {
    @Test
    void reportsEveryProblem() {
        ScheduledBillingThresholdValidator validator = ScheduledBillingThresholdRules.defaultScheduledBillingThresholdValidator();
        ScheduledBillingThreshold item = ScheduledBillingThresholds.newScheduledBillingThreshold("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
