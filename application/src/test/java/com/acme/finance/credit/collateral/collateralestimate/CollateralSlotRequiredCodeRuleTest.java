package com.acme.finance.credit.collateral.collateralestimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CollateralSlotRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        CollateralSlotRequiredCodeRule rule = new CollateralSlotRequiredCodeRule("collateral slot needs an entry");
        CollateralSlot item = CollateralSlots.newCollateralSlot("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
