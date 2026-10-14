package com.acme.finance.investor.fund.fundmetric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LegacyFundMetricRequiredCounterpartyRuleTest {
    @Test
    void flagsABlankCounterparty() {
        LegacyFundMetricRequiredCounterpartyRule rule = new LegacyFundMetricRequiredCounterpartyRule("legacy fund metric needs an entry");
        LegacyFundMetric item = LegacyFundMetrics.newLegacyFundMetric("", "");
        item.setCounterparty("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
