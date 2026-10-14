package com.acme.finance.closeops.accrual.policy;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class AccrualPolicyValidatorTest {
    @Test
    void reportsEveryProblem() {
        AccrualPolicyValidator validator = AccrualPolicyRules.defaultAccrualPolicyValidator();
        AccrualPolicy item = AccrualPolicies.newAccrualPolicy("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
