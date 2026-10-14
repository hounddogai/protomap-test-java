package com.acme.finance.leasing.rightofuse.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RightOfUseSlotRequiredSummaryRuleTest {
    @Test
    void flagsABlankSummary() {
        RightOfUseSlotRequiredSummaryRule rule = new RightOfUseSlotRequiredSummaryRule("right of use slot needs this field");
        RightOfUseSlot item = RightOfUseSlots.newRightOfUseSlot("", "");
        item.setSummary("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
