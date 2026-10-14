package com.acme.finance.taxops.provision.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ProvisionMetricRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        ProvisionMetricRequiredNameRule rule = new ProvisionMetricRequiredNameRule("provision metric needs this field");
        ProvisionMetric item = ProvisionMetrics.newProvisionMetric("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
