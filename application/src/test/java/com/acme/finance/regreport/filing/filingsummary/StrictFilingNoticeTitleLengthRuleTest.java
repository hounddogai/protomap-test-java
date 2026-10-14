package com.acme.finance.regreport.filing.filingsummary;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StrictFilingNoticeTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        StrictFilingNoticeTitleLengthRule rule = new StrictFilingNoticeTitleLengthRule(120);
        StrictFilingNotice item = StrictFilingNotices.newStrictFilingNotice("x", "y");
        item.setTitle("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
