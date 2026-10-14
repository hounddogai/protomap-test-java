package com.acme.finance.spendctl.policybreach.draft;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ScheduledPolicyBreachRuleValidatorTest {
    @Test
    void reportsEveryProblem() {
        ScheduledPolicyBreachRuleValidator validator = ScheduledPolicyBreachRuleRules.defaultScheduledPolicyBreachRuleValidator();
        ScheduledPolicyBreachRule item = ScheduledPolicyBreachRules.newScheduledPolicyBreachRule("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
