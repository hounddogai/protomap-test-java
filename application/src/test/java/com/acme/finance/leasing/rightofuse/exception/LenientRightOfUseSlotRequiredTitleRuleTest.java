package com.acme.finance.leasing.rightofuse.exception;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LenientRightOfUseSlotRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        LenientRightOfUseSlotRequiredTitleRule rule = new LenientRightOfUseSlotRequiredTitleRule("lenient right of use slot needs a value");
        LenientRightOfUseSlot item = LenientRightOfUseSlots.newLenientRightOfUseSlot("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
