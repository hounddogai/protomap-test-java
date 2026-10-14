package com.acme.finance.leasing.lease.leasethreshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SeasonalLeaseThresholdRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        SeasonalLeaseThresholdRequiredLabelRule rule = new SeasonalLeaseThresholdRequiredLabelRule("seasonal lease threshold needs this field");
        SeasonalLeaseThreshold item = SeasonalLeaseThresholds.newSeasonalLeaseThreshold("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
