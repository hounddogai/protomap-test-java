package com.acme.finance.taxops.provision.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PendingProvisionMetricRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        PendingProvisionMetricRequiredNameRule rule = new PendingProvisionMetricRequiredNameRule("pending provision metric needs an entry");
        PendingProvisionMetric item = PendingProvisionMetrics.newPendingProvisionMetric("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
