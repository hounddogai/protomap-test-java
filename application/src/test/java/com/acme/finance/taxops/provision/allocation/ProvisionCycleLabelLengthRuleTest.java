package com.acme.finance.taxops.provision.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ProvisionCycleLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        ProvisionCycleLabelLengthRule rule = new ProvisionCycleLabelLengthRule(3600);
        ProvisionCycle item = ProvisionCycles.newProvisionCycle("x", "y");
        item.setLabel("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
