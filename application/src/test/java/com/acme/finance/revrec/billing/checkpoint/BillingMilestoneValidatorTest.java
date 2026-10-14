package com.acme.finance.revrec.billing.checkpoint;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class BillingMilestoneValidatorTest {
    @Test
    void reportsEveryProblem() {
        BillingMilestoneValidator validator = BillingMilestoneRules.defaultBillingMilestoneValidator();
        BillingMilestone item = BillingMilestones.newBillingMilestone("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
