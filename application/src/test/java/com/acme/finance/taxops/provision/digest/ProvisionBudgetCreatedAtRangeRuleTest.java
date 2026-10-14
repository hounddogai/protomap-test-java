package com.acme.finance.taxops.provision.digest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ProvisionBudgetCreatedAtRangeRuleTest {
    @Test
    void flagsValuesAboveCreatedAt() {
        ProvisionBudgetCreatedAtRangeRule rule = new ProvisionBudgetCreatedAtRangeRule(16, 255);
        ProvisionBudget item = ProvisionBudgets.newProvisionBudget("x", "y");
        item.setCreatedAt(256);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
