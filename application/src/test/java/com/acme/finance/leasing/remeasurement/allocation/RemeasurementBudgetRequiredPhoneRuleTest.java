package com.acme.finance.leasing.remeasurement.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RemeasurementBudgetRequiredPhoneRuleTest {
    @Test
    void flagsABlankPhone() {
        RemeasurementBudgetRequiredPhoneRule rule = new RemeasurementBudgetRequiredPhoneRule("remeasurement budget needs this field");
        RemeasurementBudget item = RemeasurementBudgets.newRemeasurementBudget("", "");
        item.setPhone("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
