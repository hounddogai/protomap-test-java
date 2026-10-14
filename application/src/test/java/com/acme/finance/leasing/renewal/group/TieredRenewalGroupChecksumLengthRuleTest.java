package com.acme.finance.leasing.renewal.group;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TieredRenewalGroupChecksumLengthRuleTest {
    @Test
    void flagsALongChecksum() {
        TieredRenewalGroupChecksumLengthRule rule = new TieredRenewalGroupChecksumLengthRule(1000);
        TieredRenewalGroup item = TieredRenewalGroups.newTieredRenewalGroup("x", "y");
        item.setChecksum("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setChecksum("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
