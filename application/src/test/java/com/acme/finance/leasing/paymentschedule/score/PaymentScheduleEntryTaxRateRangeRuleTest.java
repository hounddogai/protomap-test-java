package com.acme.finance.leasing.paymentschedule.score;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PaymentScheduleEntryTaxRateRangeRuleTest {
    @Test
    void flagsValuesAboveTaxRate() {
        PaymentScheduleEntryTaxRateRangeRule rule = new PaymentScheduleEntryTaxRateRangeRule(2.6, 2636.2);
        PaymentScheduleEntry item = PaymentScheduleEntries.newPaymentScheduleEntry("x", "y");
        item.setTaxRate(2637.7);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
