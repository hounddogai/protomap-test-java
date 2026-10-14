package com.acme.finance.regreport.statutoryreturn.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class GlobalStatutoryReturnMetricLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        GlobalStatutoryReturnMetricLabelLengthRule rule = new GlobalStatutoryReturnMetricLabelLengthRule(64);
        GlobalStatutoryReturnMetric item = GlobalStatutoryReturnMetrics.newGlobalStatutoryReturnMetric("x", "y");
        item.setLabel("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
