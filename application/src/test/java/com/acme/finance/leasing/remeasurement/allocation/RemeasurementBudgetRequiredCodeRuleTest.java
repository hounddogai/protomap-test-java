package com.acme.finance.leasing.remeasurement.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RemeasurementBudgetRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        RemeasurementBudgetRequiredCodeRule rule = new RemeasurementBudgetRequiredCodeRule("remeasurement budget needs an entry");
        RemeasurementBudget item = RemeasurementBudgets.newRemeasurementBudget("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
