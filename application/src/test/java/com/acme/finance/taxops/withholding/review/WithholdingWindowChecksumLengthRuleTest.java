package com.acme.finance.taxops.withholding.review;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class WithholdingWindowChecksumLengthRuleTest {
    @Test
    void flagsALongChecksum() {
        WithholdingWindowChecksumLengthRule rule = new WithholdingWindowChecksumLengthRule(80);
        WithholdingWindow item = WithholdingWindows.newWithholdingWindow("x", "y");
        item.setChecksum("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setChecksum("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
