package com.acme.finance.revrec.schedule.schedulesummary;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LenientScheduleSummaryNameLengthRuleTest {
    @Test
    void flagsALongName() {
        LenientScheduleSummaryNameLengthRule rule = new LenientScheduleSummaryNameLengthRule(32);
        LenientScheduleSummary item = LenientScheduleSummaries.newLenientScheduleSummary("x", "y");
        item.setName("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
