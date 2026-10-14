package com.acme.finance.taxops.provision.provisionpreference;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ProvisionVarianceBookingDateRangeRuleTest {
    @Test
    void flagsValuesAboveBookingDate() {
        ProvisionVarianceBookingDateRangeRule rule = new ProvisionVarianceBookingDateRangeRule(64, 120);
        ProvisionVariance item = ProvisionVariances.newProvisionVariance("x", "y");
        item.setBookingDate(121);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
