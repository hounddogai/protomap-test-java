package com.acme.finance.taxops.provision.allocation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ProvisionCycleMarginRangeRuleTest {
    @Test
    void flagsValuesAboveMargin() {
        ProvisionCycleMarginRangeRule rule = new ProvisionCycleMarginRangeRule(3.7, 4236.2);
        ProvisionCycle item = ProvisionCycles.newProvisionCycle("x", "y");
        item.setMargin(4237.7);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
