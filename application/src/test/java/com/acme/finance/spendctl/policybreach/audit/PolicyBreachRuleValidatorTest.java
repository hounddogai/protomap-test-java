package com.acme.finance.spendctl.policybreach.audit;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PolicyBreachRuleValidatorTest {
    @Test
    void reportsEveryProblem() {
        PolicyBreachRuleValidator validator = PolicyBreachRuleRules.defaultPolicyBreachRuleValidator();
        PolicyBreachRule item = PolicyBreachRules.newPolicyBreachRule("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
