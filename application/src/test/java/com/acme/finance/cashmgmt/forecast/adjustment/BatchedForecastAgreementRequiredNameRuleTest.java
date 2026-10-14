package com.acme.finance.cashmgmt.forecast.adjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BatchedForecastAgreementRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        BatchedForecastAgreementRequiredNameRule rule = new BatchedForecastAgreementRequiredNameRule("batched forecast agreement needs this field");
        BatchedForecastAgreement item = BatchedForecastAgreements.newBatchedForecastAgreement("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
