package com.acme.finance.credit.creditline.profile;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FallbackCreditLineProfileBudgetRangeRuleTest {
    @Test
    void flagsValuesAboveBudget() {
        FallbackCreditLineProfileBudgetRangeRule rule = new FallbackCreditLineProfileBudgetRangeRule(6.2, 2305.6);
        FallbackCreditLineProfile item = FallbackCreditLineProfiles.newFallbackCreditLineProfile("x", "y");
        item.setBudget(2307.1);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
