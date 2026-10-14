package com.acme.finance.closeops.elimination.segment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CappedEliminationPlanCurrencyLengthRuleTest {
    @Test
    void flagsALongCurrency() {
        CappedEliminationPlanCurrencyLengthRule rule = new CappedEliminationPlanCurrencyLengthRule(64);
        CappedEliminationPlan item = CappedEliminationPlans.newCappedEliminationPlan("x", "y");
        item.setCurrency("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCurrency("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
