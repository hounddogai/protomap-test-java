package com.acme.finance.closeops.elimination.segment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CappedEliminationPlanRequiredCurrencyRuleTest {
    @Test
    void flagsABlankCurrency() {
        CappedEliminationPlanRequiredCurrencyRule rule = new CappedEliminationPlanRequiredCurrencyRule("capped elimination plan needs an entry");
        CappedEliminationPlan item = CappedEliminationPlans.newCappedEliminationPlan("", "");
        item.setCurrency("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
