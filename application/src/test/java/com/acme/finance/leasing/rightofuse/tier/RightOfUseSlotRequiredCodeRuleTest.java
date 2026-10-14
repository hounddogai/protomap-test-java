package com.acme.finance.leasing.rightofuse.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RightOfUseSlotRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        RightOfUseSlotRequiredCodeRule rule = new RightOfUseSlotRequiredCodeRule("right of use slot needs an entry");
        RightOfUseSlot item = RightOfUseSlots.newRightOfUseSlot("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
