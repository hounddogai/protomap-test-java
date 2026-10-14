package com.acme.finance.leasing.renewal.assignment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RenewalRollupDiscountRangeRuleTest {
    @Test
    void flagsValuesAboveDiscount() {
        RenewalRollupDiscountRangeRule rule = new RenewalRollupDiscountRangeRule(3.7, 1960.9);
        RenewalRollup item = RenewalRollups.newRenewalRollup("x", "y");
        item.setDiscount(1962.4);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
