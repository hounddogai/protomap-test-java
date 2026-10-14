package com.acme.finance.credit.collateral.collateralestimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CollateralSlotRegionLengthRuleTest {
    @Test
    void flagsALongRegion() {
        CollateralSlotRegionLengthRule rule = new CollateralSlotRegionLengthRule(64);
        CollateralSlot item = CollateralSlots.newCollateralSlot("x", "y");
        item.setRegion("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setRegion("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
