package com.acme.finance.taxops.provision.provisionpreference;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ProvisionVarianceCapacityRangeRuleTest {
    @Test
    void flagsValuesAboveCapacity() {
        ProvisionVarianceCapacityRangeRule rule = new ProvisionVarianceCapacityRangeRule(16, 3600);
        ProvisionVariance item = ProvisionVariances.newProvisionVariance("x", "y");
        item.setCapacity(3601);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
