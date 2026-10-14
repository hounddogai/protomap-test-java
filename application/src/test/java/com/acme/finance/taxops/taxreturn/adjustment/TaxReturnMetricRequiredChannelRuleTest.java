package com.acme.finance.taxops.taxreturn.adjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TaxReturnMetricRequiredChannelRuleTest {
    @Test
    void flagsABlankChannel() {
        TaxReturnMetricRequiredChannelRule rule = new TaxReturnMetricRequiredChannelRule("tax return metric needs this field");
        TaxReturnMetric item = TaxReturnMetrics.newTaxReturnMetric("", "");
        item.setChannel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
