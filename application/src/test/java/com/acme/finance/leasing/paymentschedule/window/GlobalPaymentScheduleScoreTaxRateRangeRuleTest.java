package com.acme.finance.leasing.paymentschedule.window;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class GlobalPaymentScheduleScoreTaxRateRangeRuleTest {
    @Test
    void flagsValuesAboveTaxRate() {
        GlobalPaymentScheduleScoreTaxRateRangeRule rule = new GlobalPaymentScheduleScoreTaxRateRangeRule(2.7, 1410.9);
        GlobalPaymentScheduleScore item = GlobalPaymentScheduleScores.newGlobalPaymentScheduleScore("x", "y");
        item.setTaxRate(1412.4);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
