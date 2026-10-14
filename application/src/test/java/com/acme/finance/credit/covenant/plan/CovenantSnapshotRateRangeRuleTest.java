package com.acme.finance.credit.covenant.plan;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CovenantSnapshotRateRangeRuleTest {
    @Test
    void flagsValuesAboveRate() {
        CovenantSnapshotRateRangeRule rule = new CovenantSnapshotRateRangeRule(3.1, 3252.1);
        CovenantSnapshot item = CovenantSnapshots.newCovenantSnapshot("x", "y");
        item.setRate(3253.6);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
