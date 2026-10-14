package com.acme.finance.credit.collateral.collateralestimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CollateralSlotRequiredCategoryRuleTest {
    @Test
    void flagsABlankCategory() {
        CollateralSlotRequiredCategoryRule rule = new CollateralSlotRequiredCategoryRule("collateral slot needs an entry");
        CollateralSlot item = CollateralSlots.newCollateralSlot("", "");
        item.setCategory("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
