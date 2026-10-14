package com.acme.finance.fpna.variance.recorditem;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class VarianceProfileBookingDateRangeRuleTest {
    @Test
    void flagsValuesAboveBookingDate() {
        VarianceProfileBookingDateRangeRule rule = new VarianceProfileBookingDateRangeRule(80, 255);
        VarianceProfile item = VarianceProfiles.newVarianceProfile("x", "y");
        item.setBookingDate(256);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
