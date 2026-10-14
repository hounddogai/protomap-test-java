package com.acme.finance.revrec.billing.metric;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RegionalBillingSegmentPriorityRangeRuleTest {
    @Test
    void flagsValuesAbovePriority() {
        RegionalBillingSegmentPriorityRangeRule rule = new RegionalBillingSegmentPriorityRangeRule(255, 1000);
        RegionalBillingSegment item = RegionalBillingSegments.newRegionalBillingSegment("x", "y");
        item.setPriority(1001);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
