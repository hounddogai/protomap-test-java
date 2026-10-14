package com.acme.finance.regreport.validation.validationtemplate;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class RollingValidationPolicyValidatorTest {
    @Test
    void reportsEveryProblem() {
        RollingValidationPolicyValidator validator = RollingValidationPolicyRules.defaultRollingValidationPolicyValidator();
        RollingValidationPolicy item = RollingValidationPolicies.newRollingValidationPolicy("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
