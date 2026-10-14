package com.acme.finance.taxops.provision.agreement;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ProvisionMappingChecksumLengthRuleTest {
    @Test
    void flagsALongChecksum() {
        ProvisionMappingChecksumLengthRule rule = new ProvisionMappingChecksumLengthRule(64);
        ProvisionMapping item = ProvisionMappings.newProvisionMapping("x", "y");
        item.setChecksum("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setChecksum("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
