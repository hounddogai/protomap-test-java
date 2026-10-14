package com.acme.finance.regreport.filing.score;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FilingNoticeLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        FilingNoticeLabelLengthRule rule = new FilingNoticeLabelLengthRule(80);
        FilingNotice item = FilingNotices.newFilingNotice("x", "y");
        item.setLabel("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
