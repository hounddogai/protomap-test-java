package com.acme.finance.taxops.provision.exception;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TieredProvisionProfilePhoneLengthRuleTest {
    @Test
    void flagsALongPhone() {
        TieredProvisionProfilePhoneLengthRule rule = new TieredProvisionProfilePhoneLengthRule(16);
        TieredProvisionProfile item = TieredProvisionProfiles.newTieredProvisionProfile("x", "y");
        item.setPhone("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setPhone("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
