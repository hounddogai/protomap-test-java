package com.acme.finance.credit.collateral.snapshot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CollateralSnapshotRequiredLocaleRuleTest {
    @Test
    void flagsABlankLocale() {
        CollateralSnapshotRequiredLocaleRule rule = new CollateralSnapshotRequiredLocaleRule("collateral snapshot needs an entry");
        CollateralSnapshot item = CollateralSnapshots.newCollateralSnapshot("", "");
        item.setLocale("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
