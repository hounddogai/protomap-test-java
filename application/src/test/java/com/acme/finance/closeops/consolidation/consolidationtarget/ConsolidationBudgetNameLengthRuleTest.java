package com.acme.finance.closeops.consolidation.consolidationtarget;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ConsolidationBudgetNameLengthRuleTest {
    @Test
    void flagsALongName() {
        ConsolidationBudgetNameLengthRule rule = new ConsolidationBudgetNameLengthRule(1000);
        ConsolidationBudget item = ConsolidationBudgets.newConsolidationBudget("x", "y");
        item.setName("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
