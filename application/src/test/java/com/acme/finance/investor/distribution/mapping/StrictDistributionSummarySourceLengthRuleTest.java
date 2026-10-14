package com.acme.finance.investor.distribution.mapping;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StrictDistributionSummarySourceLengthRuleTest {
    @Test
    void flagsALongSource() {
        StrictDistributionSummarySourceLengthRule rule = new StrictDistributionSummarySourceLengthRule(32);
        StrictDistributionSummary item = StrictDistributionSummaries.newStrictDistributionSummary("x", "y");
        item.setSource("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setSource("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
