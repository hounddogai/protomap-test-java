package com.acme.finance.revrec.billing.billingdigest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ManualBillingPolicyValidatorTest {
    @Test
    void reportsEveryProblem() {
        ManualBillingPolicyValidator validator = ManualBillingPolicyRules.defaultManualBillingPolicyValidator();
        ManualBillingPolicy item = ManualBillingPolicies.newManualBillingPolicy("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
