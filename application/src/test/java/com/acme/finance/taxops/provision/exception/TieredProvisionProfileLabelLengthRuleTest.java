package com.acme.finance.taxops.provision.exception;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TieredProvisionProfileLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        TieredProvisionProfileLabelLengthRule rule = new TieredProvisionProfileLabelLengthRule(255);
        TieredProvisionProfile item = TieredProvisionProfiles.newTieredProvisionProfile("x", "y");
        item.setLabel("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
