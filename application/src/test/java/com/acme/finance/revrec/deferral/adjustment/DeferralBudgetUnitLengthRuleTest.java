package com.acme.finance.revrec.deferral.adjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DeferralBudgetUnitLengthRuleTest {
    @Test
    void flagsALongUnit() {
        DeferralBudgetUnitLengthRule rule = new DeferralBudgetUnitLengthRule(3600);
        DeferralBudget item = DeferralBudgets.newDeferralBudget("x", "y");
        item.setUnit("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setUnit("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
