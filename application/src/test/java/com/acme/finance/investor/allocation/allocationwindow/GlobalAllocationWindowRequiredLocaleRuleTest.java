package com.acme.finance.investor.allocation.allocationwindow;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class GlobalAllocationWindowRequiredLocaleRuleTest {
    @Test
    void flagsABlankLocale() {
        GlobalAllocationWindowRequiredLocaleRule rule = new GlobalAllocationWindowRequiredLocaleRule("global allocation window needs an entry");
        GlobalAllocationWindow item = GlobalAllocationWindows.newGlobalAllocationWindow("", "");
        item.setLocale("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
