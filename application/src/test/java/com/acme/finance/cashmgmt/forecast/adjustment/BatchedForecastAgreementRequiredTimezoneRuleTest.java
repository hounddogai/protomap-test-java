package com.acme.finance.cashmgmt.forecast.adjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BatchedForecastAgreementRequiredTimezoneRuleTest {
    @Test
    void flagsABlankTimezone() {
        BatchedForecastAgreementRequiredTimezoneRule rule = new BatchedForecastAgreementRequiredTimezoneRule("batched forecast agreement needs an entry");
        BatchedForecastAgreement item = BatchedForecastAgreements.newBatchedForecastAgreement("", "");
        item.setTimezone("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
