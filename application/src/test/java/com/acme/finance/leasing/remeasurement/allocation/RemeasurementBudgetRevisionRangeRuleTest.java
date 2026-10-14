package com.acme.finance.leasing.remeasurement.allocation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RemeasurementBudgetRevisionRangeRuleTest {
    @Test
    void flagsValuesAboveRevision() {
        RemeasurementBudgetRevisionRangeRule rule = new RemeasurementBudgetRevisionRangeRule(120, 86400);
        RemeasurementBudget item = RemeasurementBudgets.newRemeasurementBudget("x", "y");
        item.setRevision(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
