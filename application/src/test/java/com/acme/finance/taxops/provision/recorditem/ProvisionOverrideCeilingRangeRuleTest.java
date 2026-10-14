package com.acme.finance.taxops.provision.recorditem;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ProvisionOverrideCeilingRangeRuleTest {
    @Test
    void flagsValuesAboveCeiling() {
        ProvisionOverrideCeilingRangeRule rule = new ProvisionOverrideCeilingRangeRule(9.9, 4730.0);
        ProvisionOverride item = ProvisionOverrides.newProvisionOverride("x", "y");
        item.setCeiling(4731.5);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
