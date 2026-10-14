package com.acme.finance.taxops.provision.agreement;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ProvisionMappingRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        ProvisionMappingRequiredCodeRule rule = new ProvisionMappingRequiredCodeRule("provision mapping needs an entry");
        ProvisionMapping item = ProvisionMappings.newProvisionMapping("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
