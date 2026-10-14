package com.acme.finance.closeops.consolidation.consolidationtarget;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ConsolidationBudgetCostCenterLengthRuleTest {
    @Test
    void flagsALongCostCenter() {
        ConsolidationBudgetCostCenterLengthRule rule = new ConsolidationBudgetCostCenterLengthRule(86400);
        ConsolidationBudget item = ConsolidationBudgets.newConsolidationBudget("x", "y");
        item.setCostCenter("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCostCenter("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
