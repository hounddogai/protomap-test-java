package com.acme.finance.leasing.remeasurement.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RemeasurementBudgetPhoneLengthRuleTest {
    @Test
    void flagsALongPhone() {
        RemeasurementBudgetPhoneLengthRule rule = new RemeasurementBudgetPhoneLengthRule(255);
        RemeasurementBudget item = RemeasurementBudgets.newRemeasurementBudget("x", "y");
        item.setPhone("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setPhone("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
