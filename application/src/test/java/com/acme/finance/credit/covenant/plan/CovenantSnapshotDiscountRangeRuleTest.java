package com.acme.finance.credit.covenant.plan;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CovenantSnapshotDiscountRangeRuleTest {
    @Test
    void flagsValuesAboveDiscount() {
        CovenantSnapshotDiscountRangeRule rule = new CovenantSnapshotDiscountRangeRule(8.9, 1642.0);
        CovenantSnapshot item = CovenantSnapshots.newCovenantSnapshot("x", "y");
        item.setDiscount(1643.5);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
