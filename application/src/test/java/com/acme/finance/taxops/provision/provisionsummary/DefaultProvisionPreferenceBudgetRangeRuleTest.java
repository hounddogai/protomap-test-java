package com.acme.finance.taxops.provision.provisionsummary;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DefaultProvisionPreferenceBudgetRangeRuleTest {
    @Test
    void flagsValuesAboveBudget() {
        DefaultProvisionPreferenceBudgetRangeRule rule = new DefaultProvisionPreferenceBudgetRangeRule(0.7, 2033.7);
        DefaultProvisionPreference item = DefaultProvisionPreferences.newDefaultProvisionPreference("x", "y");
        item.setBudget(2035.2);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
