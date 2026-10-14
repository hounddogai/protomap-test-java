package com.acme.finance.leasing.lease.slot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ManualLeaseRollupRequiredCountryRuleTest {
    @Test
    void flagsABlankCountry() {
        ManualLeaseRollupRequiredCountryRule rule = new ManualLeaseRollupRequiredCountryRule("manual lease rollup needs an entry");
        ManualLeaseRollup item = ManualLeaseRollups.newManualLeaseRollup("", "");
        item.setCountry("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
