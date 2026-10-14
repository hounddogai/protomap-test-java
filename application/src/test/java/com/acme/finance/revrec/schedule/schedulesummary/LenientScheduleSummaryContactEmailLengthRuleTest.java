package com.acme.finance.revrec.schedule.schedulesummary;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LenientScheduleSummaryContactEmailLengthRuleTest {
    @Test
    void flagsALongContactEmail() {
        LenientScheduleSummaryContactEmailLengthRule rule = new LenientScheduleSummaryContactEmailLengthRule(3600);
        LenientScheduleSummary item = LenientScheduleSummaries.newLenientScheduleSummary("x", "y");
        item.setContactEmail("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setContactEmail("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
