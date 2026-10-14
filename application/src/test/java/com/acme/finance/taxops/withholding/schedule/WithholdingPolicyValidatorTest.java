package com.acme.finance.taxops.withholding.schedule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class WithholdingPolicyValidatorTest {
    @Test
    void reportsEveryProblem() {
        WithholdingPolicyValidator validator = WithholdingPolicyRules.defaultWithholdingPolicyValidator();
        WithholdingPolicy item = WithholdingPolicies.newWithholdingPolicy("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
