package com.acme.finance.leasing.renewal.assignment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RenewalOverrideBudgetRangeRuleTest {
    @Test
    void flagsValuesAboveBudget() {
        RenewalOverrideBudgetRangeRule rule = new RenewalOverrideBudgetRangeRule(7.8, 1590.9);
        RenewalOverride item = RenewalOverrides.newRenewalOverride("x", "y");
        item.setBudget(1592.4);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
