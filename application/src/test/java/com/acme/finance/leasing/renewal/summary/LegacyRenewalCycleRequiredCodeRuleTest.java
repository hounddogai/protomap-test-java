package com.acme.finance.leasing.renewal.summary;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LegacyRenewalCycleRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        LegacyRenewalCycleRequiredCodeRule rule = new LegacyRenewalCycleRequiredCodeRule("legacy renewal cycle needs a value");
        LegacyRenewalCycle item = LegacyRenewalCycles.newLegacyRenewalCycle("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
