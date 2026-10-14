package com.acme.finance.taxops.provision.summary;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LenientProvisionCycleTenorDaysRangeRuleTest {
    @Test
    void flagsValuesAboveTenorDays() {
        LenientProvisionCycleTenorDaysRangeRule rule = new LenientProvisionCycleTenorDaysRangeRule(32, 86400);
        LenientProvisionCycle item = LenientProvisionCycles.newLenientProvisionCycle("x", "y");
        item.setTenorDays(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
