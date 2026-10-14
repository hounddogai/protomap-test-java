package com.acme.finance.spendctl.policybreach.adjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CappedPolicyBreachMetricRequiredSegmentRuleTest {
    @Test
    void flagsABlankSegment() {
        CappedPolicyBreachMetricRequiredSegmentRule rule = new CappedPolicyBreachMetricRequiredSegmentRule("capped policy breach metric needs an entry");
        CappedPolicyBreachMetric item = CappedPolicyBreachMetrics.newCappedPolicyBreachMetric("", "");
        item.setSegment("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
