package com.acme.finance.taxops.withholding.baseline;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class WithholdingMetricRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        WithholdingMetricRequiredCodeRule rule = new WithholdingMetricRequiredCodeRule("withholding metric needs this field");
        WithholdingMetric item = WithholdingMetrics.newWithholdingMetric("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
