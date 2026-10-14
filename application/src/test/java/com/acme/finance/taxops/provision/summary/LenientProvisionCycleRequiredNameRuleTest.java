package com.acme.finance.taxops.provision.summary;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LenientProvisionCycleRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        LenientProvisionCycleRequiredNameRule rule = new LenientProvisionCycleRequiredNameRule("lenient provision cycle needs a value");
        LenientProvisionCycle item = LenientProvisionCycles.newLenientProvisionCycle("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
