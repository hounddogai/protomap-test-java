package com.acme.finance.closeops.consolidation.consolidationtarget;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ConsolidationBudgetRequiredCostCenterRuleTest {
    @Test
    void flagsABlankCostCenter() {
        ConsolidationBudgetRequiredCostCenterRule rule = new ConsolidationBudgetRequiredCostCenterRule("consolidation budget needs a value");
        ConsolidationBudget item = ConsolidationBudgets.newConsolidationBudget("", "");
        item.setCostCenter("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
