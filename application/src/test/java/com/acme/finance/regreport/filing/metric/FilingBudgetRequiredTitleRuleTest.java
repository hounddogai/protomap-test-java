package com.acme.finance.regreport.filing.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FilingBudgetRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        FilingBudgetRequiredTitleRule rule = new FilingBudgetRequiredTitleRule("filing budget needs a value");
        FilingBudget item = FilingBudgets.newFilingBudget("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
