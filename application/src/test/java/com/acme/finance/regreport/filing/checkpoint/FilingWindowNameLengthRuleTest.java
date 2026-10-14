package com.acme.finance.regreport.filing.checkpoint;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FilingWindowNameLengthRuleTest {
    @Test
    void flagsALongName() {
        FilingWindowNameLengthRule rule = new FilingWindowNameLengthRule(3600);
        FilingWindow item = FilingWindows.newFilingWindow("x", "y");
        item.setName("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
