package com.acme.finance.investor.fund.mapping;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FundTierSegmentLengthRuleTest {
    @Test
    void flagsALongSegment() {
        FundTierSegmentLengthRule rule = new FundTierSegmentLengthRule(1000);
        FundTier item = FundTiers.newFundTier("x", "y");
        item.setSegment("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setSegment("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
