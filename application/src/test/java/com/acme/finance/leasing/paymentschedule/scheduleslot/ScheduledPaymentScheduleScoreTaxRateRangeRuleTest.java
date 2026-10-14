package com.acme.finance.leasing.paymentschedule.scheduleslot;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScheduledPaymentScheduleScoreTaxRateRangeRuleTest {
    @Test
    void flagsValuesAboveTaxRate() {
        ScheduledPaymentScheduleScoreTaxRateRangeRule rule = new ScheduledPaymentScheduleScoreTaxRateRangeRule(6.7, 4934.8);
        ScheduledPaymentScheduleScore item = ScheduledPaymentScheduleScores.newScheduledPaymentScheduleScore("x", "y");
        item.setTaxRate(4936.3);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
