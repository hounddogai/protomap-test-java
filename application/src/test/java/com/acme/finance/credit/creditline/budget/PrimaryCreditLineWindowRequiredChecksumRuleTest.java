package com.acme.finance.credit.creditline.budget;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PrimaryCreditLineWindowRequiredChecksumRuleTest {
    @Test
    void flagsABlankChecksum() {
        PrimaryCreditLineWindowRequiredChecksumRule rule = new PrimaryCreditLineWindowRequiredChecksumRule("primary credit line window needs this field");
        PrimaryCreditLineWindow item = PrimaryCreditLineWindows.newPrimaryCreditLineWindow("", "");
        item.setChecksum("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
