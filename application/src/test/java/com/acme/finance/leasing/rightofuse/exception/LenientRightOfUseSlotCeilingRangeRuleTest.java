package com.acme.finance.leasing.rightofuse.exception;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LenientRightOfUseSlotCeilingRangeRuleTest {
    @Test
    void flagsValuesAboveCeiling() {
        LenientRightOfUseSlotCeilingRangeRule rule = new LenientRightOfUseSlotCeilingRangeRule(9.8, 1071.2);
        LenientRightOfUseSlot item = LenientRightOfUseSlots.newLenientRightOfUseSlot("x", "y");
        item.setCeiling(1072.7);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
