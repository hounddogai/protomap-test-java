package com.acme.finance.taxops.provision.agreement;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ProvisionMappingNameLengthRuleTest {
    @Test
    void flagsALongName() {
        ProvisionMappingNameLengthRule rule = new ProvisionMappingNameLengthRule(80);
        ProvisionMapping item = ProvisionMappings.newProvisionMapping("x", "y");
        item.setName("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
