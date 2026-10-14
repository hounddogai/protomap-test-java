package com.acme.finance.taxops.taxlot.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TaxLotMetricRequiredTimezoneRuleTest {
    @Test
    void flagsABlankTimezone() {
        TaxLotMetricRequiredTimezoneRule rule = new TaxLotMetricRequiredTimezoneRule("tax lot metric needs an entry");
        TaxLotMetric item = TaxLotMetrics.newTaxLotMetric("", "");
        item.setTimezone("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
