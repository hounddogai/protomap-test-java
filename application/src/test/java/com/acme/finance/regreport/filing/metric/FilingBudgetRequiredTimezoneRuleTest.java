package com.acme.finance.regreport.filing.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FilingBudgetRequiredTimezoneRuleTest {
    @Test
    void flagsABlankTimezone() {
        FilingBudgetRequiredTimezoneRule rule = new FilingBudgetRequiredTimezoneRule("filing budget needs an entry");
        FilingBudget item = FilingBudgets.newFilingBudget("", "");
        item.setTimezone("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
