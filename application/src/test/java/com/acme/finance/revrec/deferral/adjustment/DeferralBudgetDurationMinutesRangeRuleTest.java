package com.acme.finance.revrec.deferral.adjustment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DeferralBudgetDurationMinutesRangeRuleTest {
    @Test
    void flagsValuesAboveDurationMinutes() {
        DeferralBudgetDurationMinutesRangeRule rule = new DeferralBudgetDurationMinutesRangeRule(16, 80);
        DeferralBudget item = DeferralBudgets.newDeferralBudget("x", "y");
        item.setDurationMinutes(81);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
