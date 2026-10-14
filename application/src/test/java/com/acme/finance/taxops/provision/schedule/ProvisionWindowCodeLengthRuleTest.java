package com.acme.finance.taxops.provision.schedule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ProvisionWindowCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        ProvisionWindowCodeLengthRule rule = new ProvisionWindowCodeLengthRule(255);
        ProvisionWindow item = ProvisionWindows.newProvisionWindow("x", "y");
        item.setCode("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
