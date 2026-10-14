package com.acme.finance.leasing.renewal.group;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TieredRenewalGroupRequiredChecksumRuleTest {
    @Test
    void flagsABlankChecksum() {
        TieredRenewalGroupRequiredChecksumRule rule = new TieredRenewalGroupRequiredChecksumRule("tiered renewal group needs this field");
        TieredRenewalGroup item = TieredRenewalGroups.newTieredRenewalGroup("", "");
        item.setChecksum("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
