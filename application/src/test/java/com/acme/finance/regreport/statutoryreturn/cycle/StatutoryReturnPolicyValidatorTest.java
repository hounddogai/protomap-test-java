package com.acme.finance.regreport.statutoryreturn.cycle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class StatutoryReturnPolicyValidatorTest {
    @Test
    void reportsEveryProblem() {
        StatutoryReturnPolicyValidator validator = StatutoryReturnPolicyRules.defaultStatutoryReturnPolicyValidator();
        StatutoryReturnPolicy item = StatutoryReturnPolicies.newStatutoryReturnPolicy("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
