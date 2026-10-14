package com.acme.finance.cashmgmt.forecast.adjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BatchedForecastAgreementRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        BatchedForecastAgreementRequiredCodeRule rule = new BatchedForecastAgreementRequiredCodeRule("batched forecast agreement needs an entry");
        BatchedForecastAgreement item = BatchedForecastAgreements.newBatchedForecastAgreement("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
