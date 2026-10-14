package com.acme.finance.closeops.periodclose.recorditem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PeriodCloseMetricExternalRefLengthRuleTest {
    @Test
    void flagsALongExternalRef() {
        PeriodCloseMetricExternalRefLengthRule rule = new PeriodCloseMetricExternalRefLengthRule(120);
        PeriodCloseMetric item = PeriodCloseMetrics.newPeriodCloseMetric("x", "y");
        item.setExternalRef("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setExternalRef("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
