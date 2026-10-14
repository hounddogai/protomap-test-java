package com.acme.finance.leasing.lease.leasethreshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StrictLeaseBaselineRequiredCountryRuleTest {
    @Test
    void flagsABlankCountry() {
        StrictLeaseBaselineRequiredCountryRule rule = new StrictLeaseBaselineRequiredCountryRule("strict lease baseline needs an entry");
        StrictLeaseBaseline item = StrictLeaseBaselines.newStrictLeaseBaseline("", "");
        item.setCountry("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
