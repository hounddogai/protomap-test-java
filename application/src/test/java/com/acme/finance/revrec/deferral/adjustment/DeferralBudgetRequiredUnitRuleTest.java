package com.acme.finance.revrec.deferral.adjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DeferralBudgetRequiredUnitRuleTest {
    @Test
    void flagsABlankUnit() {
        DeferralBudgetRequiredUnitRule rule = new DeferralBudgetRequiredUnitRule("deferral budget needs this field");
        DeferralBudget item = DeferralBudgets.newDeferralBudget("", "");
        item.setUnit("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
