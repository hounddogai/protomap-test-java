package com.acme.finance.leasing.rightofuse.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RightOfUseSlotNameLengthRuleTest {
    @Test
    void flagsALongName() {
        RightOfUseSlotNameLengthRule rule = new RightOfUseSlotNameLengthRule(64);
        RightOfUseSlot item = RightOfUseSlots.newRightOfUseSlot("x", "y");
        item.setName("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
