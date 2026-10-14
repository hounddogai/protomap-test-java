package com.acme.finance.credit.collateral.collateralestimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CollateralSlotCategoryLengthRuleTest {
    @Test
    void flagsALongCategory() {
        CollateralSlotCategoryLengthRule rule = new CollateralSlotCategoryLengthRule(80);
        CollateralSlot item = CollateralSlots.newCollateralSlot("x", "y");
        item.setCategory("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCategory("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
