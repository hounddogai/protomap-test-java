package com.acme.finance.leasing.remeasurement.quota;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RemeasurementQuotaCapacityRangeRuleTest {
    @Test
    void flagsValuesAboveCapacity() {
        RemeasurementQuotaCapacityRangeRule rule = new RemeasurementQuotaCapacityRangeRule(32, 86400);
        RemeasurementQuota item = RemeasurementQuotas.newRemeasurementQuota("x", "y");
        item.setCapacity(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
