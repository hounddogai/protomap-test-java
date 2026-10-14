package com.acme.finance.leasing.rightofuse.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RightOfUseEntryRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        RightOfUseEntryRequiredCodeRule rule = new RightOfUseEntryRequiredCodeRule("right of use entry needs a value");
        RightOfUseEntry item = RightOfUseEntries.newRightOfUseEntry("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
