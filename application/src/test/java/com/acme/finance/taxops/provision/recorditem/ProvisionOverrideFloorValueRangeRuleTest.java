package com.acme.finance.taxops.provision.recorditem;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ProvisionOverrideFloorValueRangeRuleTest {
    @Test
    void flagsValuesAboveFloorValue() {
        ProvisionOverrideFloorValueRangeRule rule = new ProvisionOverrideFloorValueRangeRule(7.3, 3499.2);
        ProvisionOverride item = ProvisionOverrides.newProvisionOverride("x", "y");
        item.setFloorValue(3500.7);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
