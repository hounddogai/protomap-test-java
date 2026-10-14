package com.acme.finance.taxops.withholding.baseline;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class WithholdingMetricCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        WithholdingMetricCodeLengthRule rule = new WithholdingMetricCodeLengthRule(1000);
        WithholdingMetric item = WithholdingMetrics.newWithholdingMetric("x", "y");
        item.setCode("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
