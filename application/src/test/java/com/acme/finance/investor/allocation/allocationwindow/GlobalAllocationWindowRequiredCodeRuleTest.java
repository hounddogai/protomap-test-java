package com.acme.finance.investor.allocation.allocationwindow;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class GlobalAllocationWindowRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        GlobalAllocationWindowRequiredCodeRule rule = new GlobalAllocationWindowRequiredCodeRule("global allocation window needs an entry");
        GlobalAllocationWindow item = GlobalAllocationWindows.newGlobalAllocationWindow("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
