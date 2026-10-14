package com.acme.finance.investor.distribution.budget;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DistributionSegmentCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        DistributionSegmentCodeLengthRule rule = new DistributionSegmentCodeLengthRule(32);
        DistributionSegment item = DistributionSegments.newDistributionSegment("x", "y");
        item.setCode("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
