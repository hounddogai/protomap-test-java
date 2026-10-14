package com.acme.finance.leasing.lease.leasethreshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SeasonalLeaseThresholdSegmentLengthRuleTest {
    @Test
    void flagsALongSegment() {
        SeasonalLeaseThresholdSegmentLengthRule rule = new SeasonalLeaseThresholdSegmentLengthRule(86400);
        SeasonalLeaseThreshold item = SeasonalLeaseThresholds.newSeasonalLeaseThreshold("x", "y");
        item.setSegment("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setSegment("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
