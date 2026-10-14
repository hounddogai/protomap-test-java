package com.acme.finance.leasing.rightofuse.exception;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LenientRightOfUseSlotVersionRangeRuleTest {
    @Test
    void flagsValuesAboveVersion() {
        LenientRightOfUseSlotVersionRangeRule rule = new LenientRightOfUseSlotVersionRangeRule(64, 255);
        LenientRightOfUseSlot item = LenientRightOfUseSlots.newLenientRightOfUseSlot("x", "y");
        item.setVersion(256);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
