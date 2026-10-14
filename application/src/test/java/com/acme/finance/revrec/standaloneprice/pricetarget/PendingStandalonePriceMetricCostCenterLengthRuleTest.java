package com.acme.finance.revrec.standaloneprice.pricetarget;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PendingStandalonePriceMetricCostCenterLengthRuleTest {
    @Test
    void flagsALongCostCenter() {
        PendingStandalonePriceMetricCostCenterLengthRule rule = new PendingStandalonePriceMetricCostCenterLengthRule(3600);
        PendingStandalonePriceMetric item = PendingStandalonePriceMetrics.newPendingStandalonePriceMetric("x", "y");
        item.setCostCenter("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCostCenter("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
