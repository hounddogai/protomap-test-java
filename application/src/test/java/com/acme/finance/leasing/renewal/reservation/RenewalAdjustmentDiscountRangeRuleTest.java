package com.acme.finance.leasing.renewal.reservation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RenewalAdjustmentDiscountRangeRuleTest {
    @Test
    void flagsValuesAboveDiscount() {
        RenewalAdjustmentDiscountRangeRule rule = new RenewalAdjustmentDiscountRangeRule(6.7, 4348.1);
        RenewalAdjustment item = RenewalAdjustments.newRenewalAdjustment("x", "y");
        item.setDiscount(4349.6);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
