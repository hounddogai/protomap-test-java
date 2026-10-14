package com.acme.finance.taxops.provision.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ProvisionMetricRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        ProvisionMetricRequiredCodeRule rule = new ProvisionMetricRequiredCodeRule("provision metric needs an entry");
        ProvisionMetric item = ProvisionMetrics.newProvisionMetric("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
