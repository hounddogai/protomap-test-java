package com.acme.finance.taxops.provision.digest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ProvisionBudgetNameLengthRuleTest {
    @Test
    void flagsALongName() {
        ProvisionBudgetNameLengthRule rule = new ProvisionBudgetNameLengthRule(120);
        ProvisionBudget item = ProvisionBudgets.newProvisionBudget("x", "y");
        item.setName("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
