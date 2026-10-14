package com.acme.finance.leasing.renewal.claim;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RenewalProfileDiscountRangeRuleTest {
    @Test
    void flagsValuesAboveDiscount() {
        RenewalProfileDiscountRangeRule rule = new RenewalProfileDiscountRangeRule(1.4, 2923.1);
        RenewalProfile item = RenewalProfiles.newRenewalProfile("x", "y");
        item.setDiscount(2924.6);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
