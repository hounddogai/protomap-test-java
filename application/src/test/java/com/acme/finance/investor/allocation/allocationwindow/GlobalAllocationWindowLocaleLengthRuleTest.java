package com.acme.finance.investor.allocation.allocationwindow;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class GlobalAllocationWindowLocaleLengthRuleTest {
    @Test
    void flagsALongLocale() {
        GlobalAllocationWindowLocaleLengthRule rule = new GlobalAllocationWindowLocaleLengthRule(64);
        GlobalAllocationWindow item = GlobalAllocationWindows.newGlobalAllocationWindow("x", "y");
        item.setLocale("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLocale("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
