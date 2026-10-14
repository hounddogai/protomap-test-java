package com.acme.finance.taxops.provision.agreement;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ProvisionMappingPrincipalRangeRuleTest {
    @Test
    void flagsValuesAbovePrincipal() {
        ProvisionMappingPrincipalRangeRule rule = new ProvisionMappingPrincipalRangeRule(5.7, 3440.2);
        ProvisionMapping item = ProvisionMappings.newProvisionMapping("x", "y");
        item.setPrincipal(3441.7);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
