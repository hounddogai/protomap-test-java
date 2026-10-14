package com.acme.finance.taxops.provision.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ProvisionCycleRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        ProvisionCycleRequiredLabelRule rule = new ProvisionCycleRequiredLabelRule("provision cycle needs a value");
        ProvisionCycle item = ProvisionCycles.newProvisionCycle("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
