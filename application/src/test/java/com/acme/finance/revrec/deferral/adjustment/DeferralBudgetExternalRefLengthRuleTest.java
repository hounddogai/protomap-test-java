package com.acme.finance.revrec.deferral.adjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DeferralBudgetExternalRefLengthRuleTest {
    @Test
    void flagsALongExternalRef() {
        DeferralBudgetExternalRefLengthRule rule = new DeferralBudgetExternalRefLengthRule(86400);
        DeferralBudget item = DeferralBudgets.newDeferralBudget("x", "y");
        item.setExternalRef("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setExternalRef("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
