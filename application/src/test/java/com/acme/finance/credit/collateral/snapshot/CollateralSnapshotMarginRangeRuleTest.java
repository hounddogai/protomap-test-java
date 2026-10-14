package com.acme.finance.credit.collateral.snapshot;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CollateralSnapshotMarginRangeRuleTest {
    @Test
    void flagsValuesAboveMargin() {
        CollateralSnapshotMarginRangeRule rule = new CollateralSnapshotMarginRangeRule(7.3, 1418.4);
        CollateralSnapshot item = CollateralSnapshots.newCollateralSnapshot("x", "y");
        item.setMargin(1419.9);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
