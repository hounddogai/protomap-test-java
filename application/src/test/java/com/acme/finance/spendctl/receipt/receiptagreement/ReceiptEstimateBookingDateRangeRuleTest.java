package com.acme.finance.spendctl.receipt.receiptagreement;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ReceiptEstimateBookingDateRangeRuleTest {
    @Test
    void flagsValuesAboveBookingDate() {
        ReceiptEstimateBookingDateRangeRule rule = new ReceiptEstimateBookingDateRangeRule(64, 86400);
        ReceiptEstimate item = ReceiptEstimates.newReceiptEstimate("x", "y");
        item.setBookingDate(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
