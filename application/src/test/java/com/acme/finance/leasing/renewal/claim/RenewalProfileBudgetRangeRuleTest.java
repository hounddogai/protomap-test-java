package com.acme.finance.leasing.renewal.claim;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RenewalProfileBudgetRangeRuleTest {
    @Test
    void flagsValuesAboveBudget() {
        RenewalProfileBudgetRangeRule rule = new RenewalProfileBudgetRangeRule(2.1, 4260.2);
        RenewalProfile item = RenewalProfiles.newRenewalProfile("x", "y");
        item.setBudget(4261.7);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
