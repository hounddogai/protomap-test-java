package com.acme.finance.credit.collateral.snapshot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CollateralSnapshotCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        CollateralSnapshotCodeLengthRule rule = new CollateralSnapshotCodeLengthRule(80);
        CollateralSnapshot item = CollateralSnapshots.newCollateralSnapshot("x", "y");
        item.setCode("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
