package com.acme.finance.taxops.provision.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ProvisionMetricFiscalPeriodLengthRuleTest {
    @Test
    void flagsALongFiscalPeriod() {
        ProvisionMetricFiscalPeriodLengthRule rule = new ProvisionMetricFiscalPeriodLengthRule(86400);
        ProvisionMetric item = ProvisionMetrics.newProvisionMetric("x", "y");
        item.setFiscalPeriod("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setFiscalPeriod("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
