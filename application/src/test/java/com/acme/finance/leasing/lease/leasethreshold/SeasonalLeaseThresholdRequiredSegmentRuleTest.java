package com.acme.finance.leasing.lease.leasethreshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SeasonalLeaseThresholdRequiredSegmentRuleTest {
    @Test
    void flagsABlankSegment() {
        SeasonalLeaseThresholdRequiredSegmentRule rule = new SeasonalLeaseThresholdRequiredSegmentRule("seasonal lease threshold needs an entry");
        SeasonalLeaseThreshold item = SeasonalLeaseThresholds.newSeasonalLeaseThreshold("", "");
        item.setSegment("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
