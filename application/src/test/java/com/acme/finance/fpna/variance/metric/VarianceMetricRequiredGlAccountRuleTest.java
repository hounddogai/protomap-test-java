package com.acme.finance.fpna.variance.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class VarianceMetricRequiredGlAccountRuleTest {
    @Test
    void flagsABlankGlAccount() {
        VarianceMetricRequiredGlAccountRule rule = new VarianceMetricRequiredGlAccountRule("variance metric needs an entry");
        VarianceMetric item = VarianceMetrics.newVarianceMetric("", "");
        item.setGlAccount("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
