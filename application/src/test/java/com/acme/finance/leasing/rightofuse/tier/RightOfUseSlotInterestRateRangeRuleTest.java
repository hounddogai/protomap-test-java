package com.acme.finance.leasing.rightofuse.tier;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RightOfUseSlotInterestRateRangeRuleTest {
    @Test
    void flagsValuesAboveInterestRate() {
        RightOfUseSlotInterestRateRangeRule rule = new RightOfUseSlotInterestRateRangeRule(4.1, 4276.6);
        RightOfUseSlot item = RightOfUseSlots.newRightOfUseSlot("x", "y");
        item.setInterestRate(4278.1);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
