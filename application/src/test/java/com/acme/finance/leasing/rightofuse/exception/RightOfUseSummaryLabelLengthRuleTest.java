package com.acme.finance.leasing.rightofuse.exception;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RightOfUseSummaryLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        RightOfUseSummaryLabelLengthRule rule = new RightOfUseSummaryLabelLengthRule(1000);
        RightOfUseSummary item = RightOfUseSummaries.newRightOfUseSummary("x", "y");
        item.setLabel("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
