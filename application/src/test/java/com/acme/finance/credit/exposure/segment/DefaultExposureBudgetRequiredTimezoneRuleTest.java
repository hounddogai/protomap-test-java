package com.acme.finance.credit.exposure.segment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DefaultExposureBudgetRequiredTimezoneRuleTest {
    @Test
    void flagsABlankTimezone() {
        DefaultExposureBudgetRequiredTimezoneRule rule = new DefaultExposureBudgetRequiredTimezoneRule("default exposure budget needs an entry");
        DefaultExposureBudget item = DefaultExposureBudgets.newDefaultExposureBudget("", "");
        item.setTimezone("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
