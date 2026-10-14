package com.acme.finance.leasing.remeasurement.allocation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RemeasurementBudgetTenorDaysRangeRuleTest {
    @Test
    void flagsValuesAboveTenorDays() {
        RemeasurementBudgetTenorDaysRangeRule rule = new RemeasurementBudgetTenorDaysRangeRule(32, 80);
        RemeasurementBudget item = RemeasurementBudgets.newRemeasurementBudget("x", "y");
        item.setTenorDays(81);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
