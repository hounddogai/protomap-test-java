package com.acme.finance.credit.exposure.snapshot;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ExposureSnapshotBudgetRangeRuleTest {
    @Test
    void flagsValuesAboveBudget() {
        ExposureSnapshotBudgetRangeRule rule = new ExposureSnapshotBudgetRangeRule(6.1, 587.2);
        ExposureSnapshot item = ExposureSnapshots.newExposureSnapshot("x", "y");
        item.setBudget(588.7);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
