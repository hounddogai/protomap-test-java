package com.acme.finance.taxops.provision.summary;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LenientProvisionCycleNameLengthRuleTest {
    @Test
    void flagsALongName() {
        LenientProvisionCycleNameLengthRule rule = new LenientProvisionCycleNameLengthRule(3600);
        LenientProvisionCycle item = LenientProvisionCycles.newLenientProvisionCycle("x", "y");
        item.setName("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
