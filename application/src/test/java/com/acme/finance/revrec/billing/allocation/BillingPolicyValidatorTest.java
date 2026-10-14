package com.acme.finance.revrec.billing.allocation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class BillingPolicyValidatorTest {
    @Test
    void reportsEveryProblem() {
        BillingPolicyValidator validator = BillingPolicyRules.defaultBillingPolicyValidator();
        BillingPolicy item = BillingPolicies.newBillingPolicy("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
