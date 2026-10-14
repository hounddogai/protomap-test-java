package com.acme.finance.taxops.provision.agreement;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ProvisionMappingCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        ProvisionMappingCodeLengthRule rule = new ProvisionMappingCodeLengthRule(80);
        ProvisionMapping item = ProvisionMappings.newProvisionMapping("x", "y");
        item.setCode("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
