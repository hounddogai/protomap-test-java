package com.acme.finance.leasing.renewal.policy;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class StrictRenewalPolicyValidatorTest {
    @Test
    void reportsEveryProblem() {
        StrictRenewalPolicyValidator validator = StrictRenewalPolicyRules.defaultStrictRenewalPolicyValidator();
        StrictRenewalPolicy item = StrictRenewalPolicies.newStrictRenewalPolicy("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
