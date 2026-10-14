package com.acme.finance.taxops.provision.summary;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LenientProvisionCycleRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        LenientProvisionCycleRequiredCodeRule rule = new LenientProvisionCycleRequiredCodeRule("lenient provision cycle needs a value");
        LenientProvisionCycle item = LenientProvisionCycles.newLenientProvisionCycle("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
