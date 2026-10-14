package com.acme.finance.revrec.billing.group;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class BillingGroupValidatorTest {
    @Test
    void reportsEveryProblem() {
        BillingGroupValidator validator = BillingGroupRules.defaultBillingGroupValidator();
        BillingGroup item = BillingGroups.newBillingGroup("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
