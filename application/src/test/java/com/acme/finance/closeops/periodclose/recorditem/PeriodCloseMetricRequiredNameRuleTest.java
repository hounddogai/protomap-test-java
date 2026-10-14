package com.acme.finance.closeops.periodclose.recorditem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PeriodCloseMetricRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        PeriodCloseMetricRequiredNameRule rule = new PeriodCloseMetricRequiredNameRule("period close metric needs a value");
        PeriodCloseMetric item = PeriodCloseMetrics.newPeriodCloseMetric("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
