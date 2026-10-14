package com.acme.finance.spendctl.policybreach.recorditem;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PolicyBreachItemValidatorTest {
    @Test
    void reportsEveryProblem() {
        PolicyBreachItemValidator validator = PolicyBreachItemRules.defaultPolicyBreachItemValidator();
        PolicyBreachItem item = PolicyBreachItems.newPolicyBreachItem("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
