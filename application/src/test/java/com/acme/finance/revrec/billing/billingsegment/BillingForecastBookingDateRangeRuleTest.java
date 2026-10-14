package com.acme.finance.revrec.billing.billingsegment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BillingForecastBookingDateRangeRuleTest {
    @Test
    void flagsValuesAboveBookingDate() {
        BillingForecastBookingDateRangeRule rule = new BillingForecastBookingDateRangeRule(255, 3600);
        BillingForecast item = BillingForecasts.newBillingForecast("x", "y");
        item.setBookingDate(3601);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
