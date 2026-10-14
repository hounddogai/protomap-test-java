package com.acme.finance.closeops.periodclose.recorditem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PeriodCloseMetricRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        PeriodCloseMetricRequiredCodeRule rule = new PeriodCloseMetricRequiredCodeRule("period close metric needs an entry");
        PeriodCloseMetric item = PeriodCloseMetrics.newPeriodCloseMetric("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
