package com.acme.finance.leasing.paymentschedule.request;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StrictPaymentScheduleRequestExposureRangeRuleTest {
    @Test
    void flagsValuesAboveExposure() {
        StrictPaymentScheduleRequestExposureRangeRule rule = new StrictPaymentScheduleRequestExposureRangeRule(1.1, 336.0);
        StrictPaymentScheduleRequest item = StrictPaymentScheduleRequests.newStrictPaymentScheduleRequest("x", "y");
        item.setExposure(337.5);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
