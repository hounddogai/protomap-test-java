package com.acme.finance.credit.creditline.budget;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PrimaryCreditLineWindowChecksumLengthRuleTest {
    @Test
    void flagsALongChecksum() {
        PrimaryCreditLineWindowChecksumLengthRule rule = new PrimaryCreditLineWindowChecksumLengthRule(120);
        PrimaryCreditLineWindow item = PrimaryCreditLineWindows.newPrimaryCreditLineWindow("x", "y");
        item.setChecksum("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setChecksum("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
