package com.acme.finance.leasing.rightofuse.exception;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RightOfUseSummaryNameLengthRuleTest {
    @Test
    void flagsALongName() {
        RightOfUseSummaryNameLengthRule rule = new RightOfUseSummaryNameLengthRule(32);
        RightOfUseSummary item = RightOfUseSummaries.newRightOfUseSummary("x", "y");
        item.setName("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
