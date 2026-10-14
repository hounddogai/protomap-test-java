package com.acme.finance.leasing.remeasurement.quota;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RemeasurementQuotaRequiredCategoryRuleTest {
    @Test
    void flagsABlankCategory() {
        RemeasurementQuotaRequiredCategoryRule rule = new RemeasurementQuotaRequiredCategoryRule("remeasurement quota needs a value");
        RemeasurementQuota item = RemeasurementQuotas.newRemeasurementQuota("", "");
        item.setCategory("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
