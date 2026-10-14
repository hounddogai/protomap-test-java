package com.acme.finance.investor.distribution.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DistributionRequestRequiredSegmentRuleTest {
    @Test
    void flagsABlankSegment() {
        DistributionRequestRequiredSegmentRule rule = new DistributionRequestRequiredSegmentRule("distribution request needs this field");
        DistributionRequest item = DistributionRequests.newDistributionRequest("", "");
        item.setSegment("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
