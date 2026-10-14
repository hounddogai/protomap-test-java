package com.acme.finance.taxops.provision.agreement;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ProvisionMappingMarginRangeRuleTest {
    @Test
    void flagsValuesAboveMargin() {
        ProvisionMappingMarginRangeRule rule = new ProvisionMappingMarginRangeRule(6.8, 2249.5);
        ProvisionMapping item = ProvisionMappings.newProvisionMapping("x", "y");
        item.setMargin(2251.0);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
