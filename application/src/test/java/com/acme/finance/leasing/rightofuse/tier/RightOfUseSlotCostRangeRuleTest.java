package com.acme.finance.leasing.rightofuse.tier;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RightOfUseSlotCostRangeRuleTest {
    @Test
    void flagsValuesAboveCost() {
        RightOfUseSlotCostRangeRule rule = new RightOfUseSlotCostRangeRule(6.8, 555.8);
        RightOfUseSlot item = RightOfUseSlots.newRightOfUseSlot("x", "y");
        item.setCost(557.3);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
