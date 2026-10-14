package com.acme.finance.leasing.rightofuse.exception;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LenientRightOfUseSlotTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        LenientRightOfUseSlotTitleLengthRule rule = new LenientRightOfUseSlotTitleLengthRule(80);
        LenientRightOfUseSlot item = LenientRightOfUseSlots.newLenientRightOfUseSlot("x", "y");
        item.setTitle("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
