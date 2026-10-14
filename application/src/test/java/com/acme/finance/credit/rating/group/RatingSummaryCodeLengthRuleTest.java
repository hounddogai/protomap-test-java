package com.acme.finance.credit.rating.group;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RatingSummaryCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        RatingSummaryCodeLengthRule rule = new RatingSummaryCodeLengthRule(80);
        RatingSummary item = RatingSummaries.newRatingSummary("x", "y");
        item.setCode("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
