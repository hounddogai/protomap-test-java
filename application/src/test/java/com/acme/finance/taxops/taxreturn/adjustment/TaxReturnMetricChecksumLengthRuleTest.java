package com.acme.finance.taxops.taxreturn.adjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TaxReturnMetricChecksumLengthRuleTest {
    @Test
    void flagsALongChecksum() {
        TaxReturnMetricChecksumLengthRule rule = new TaxReturnMetricChecksumLengthRule(64);
        TaxReturnMetric item = TaxReturnMetrics.newTaxReturnMetric("x", "y");
        item.setChecksum("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setChecksum("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
