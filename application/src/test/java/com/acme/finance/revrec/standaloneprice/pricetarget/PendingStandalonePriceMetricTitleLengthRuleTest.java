package com.acme.finance.revrec.standaloneprice.pricetarget;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PendingStandalonePriceMetricTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        PendingStandalonePriceMetricTitleLengthRule rule = new PendingStandalonePriceMetricTitleLengthRule(64);
        PendingStandalonePriceMetric item = PendingStandalonePriceMetrics.newPendingStandalonePriceMetric("x", "y");
        item.setTitle("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
