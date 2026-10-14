package com.acme.finance.regreport.statutoryreturn.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StatutoryReturnMetricCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        StatutoryReturnMetricCodeLengthRule rule = new StatutoryReturnMetricCodeLengthRule(80);
        StatutoryReturnMetric item = StatutoryReturnMetrics.newStatutoryReturnMetric("x", "y");
        item.setCode("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
