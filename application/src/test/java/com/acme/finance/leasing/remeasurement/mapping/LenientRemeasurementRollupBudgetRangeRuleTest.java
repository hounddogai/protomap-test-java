package com.acme.finance.leasing.remeasurement.mapping;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LenientRemeasurementRollupBudgetRangeRuleTest {
    @Test
    void flagsValuesAboveBudget() {
        LenientRemeasurementRollupBudgetRangeRule rule = new LenientRemeasurementRollupBudgetRangeRule(3.0, 983.5);
        LenientRemeasurementRollup item = LenientRemeasurementRollups.newLenientRemeasurementRollup("x", "y");
        item.setBudget(985.0);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
