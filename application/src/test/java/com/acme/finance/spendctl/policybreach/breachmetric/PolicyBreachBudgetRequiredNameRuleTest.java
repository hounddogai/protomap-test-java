package com.acme.finance.spendctl.policybreach.breachmetric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PolicyBreachBudgetRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        PolicyBreachBudgetRequiredNameRule rule = new PolicyBreachBudgetRequiredNameRule("policy breach budget needs this field");
        PolicyBreachBudget item = PolicyBreachBudgets.newPolicyBreachBudget("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
