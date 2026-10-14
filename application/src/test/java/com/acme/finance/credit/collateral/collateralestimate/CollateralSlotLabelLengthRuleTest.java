package com.acme.finance.credit.collateral.collateralestimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CollateralSlotLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        CollateralSlotLabelLengthRule rule = new CollateralSlotLabelLengthRule(86400);
        CollateralSlot item = CollateralSlots.newCollateralSlot("x", "y");
        item.setLabel("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
