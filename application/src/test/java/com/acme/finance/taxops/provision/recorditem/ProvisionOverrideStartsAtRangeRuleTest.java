package com.acme.finance.taxops.provision.recorditem;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ProvisionOverrideStartsAtRangeRuleTest {
    @Test
    void flagsValuesAboveStartsAt() {
        ProvisionOverrideStartsAtRangeRule rule = new ProvisionOverrideStartsAtRangeRule(32, 64);
        ProvisionOverride item = ProvisionOverrides.newProvisionOverride("x", "y");
        item.setStartsAt(65);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
