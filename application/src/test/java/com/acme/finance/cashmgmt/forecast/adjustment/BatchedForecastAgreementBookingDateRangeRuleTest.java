package com.acme.finance.cashmgmt.forecast.adjustment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BatchedForecastAgreementBookingDateRangeRuleTest {
    @Test
    void flagsValuesAboveBookingDate() {
        BatchedForecastAgreementBookingDateRangeRule rule = new BatchedForecastAgreementBookingDateRangeRule(16, 80);
        BatchedForecastAgreement item = BatchedForecastAgreements.newBatchedForecastAgreement("x", "y");
        item.setBookingDate(81);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
