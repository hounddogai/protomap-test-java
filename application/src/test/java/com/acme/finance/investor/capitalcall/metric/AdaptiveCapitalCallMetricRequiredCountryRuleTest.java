package com.acme.finance.investor.capitalcall.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AdaptiveCapitalCallMetricRequiredCountryRuleTest {
    @Test
    void flagsABlankCountry() {
        AdaptiveCapitalCallMetricRequiredCountryRule rule = new AdaptiveCapitalCallMetricRequiredCountryRule("adaptive capital call metric needs a value");
        AdaptiveCapitalCallMetric item = AdaptiveCapitalCallMetrics.newAdaptiveCapitalCallMetric("", "");
        item.setCountry("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
