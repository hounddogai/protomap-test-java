package com.acme.finance.regreport.statutoryreturn.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class GlobalStatutoryReturnMetricRequiredSegmentRuleTest {
    @Test
    void flagsABlankSegment() {
        GlobalStatutoryReturnMetricRequiredSegmentRule rule = new GlobalStatutoryReturnMetricRequiredSegmentRule("global statutory return metric needs a value");
        GlobalStatutoryReturnMetric item = GlobalStatutoryReturnMetrics.newGlobalStatutoryReturnMetric("", "");
        item.setSegment("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
