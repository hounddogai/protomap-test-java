package com.acme.finance.taxops.provision.summary;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LenientProvisionCycleCeilingRangeRuleTest {
    @Test
    void flagsValuesAboveCeiling() {
        LenientProvisionCycleCeilingRangeRule rule = new LenientProvisionCycleCeilingRangeRule(1.8, 4983.5);
        LenientProvisionCycle item = LenientProvisionCycles.newLenientProvisionCycle("x", "y");
        item.setCeiling(4985.0);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
