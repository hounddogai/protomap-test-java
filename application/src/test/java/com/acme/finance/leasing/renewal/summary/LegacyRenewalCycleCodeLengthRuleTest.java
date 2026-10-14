package com.acme.finance.leasing.renewal.summary;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LegacyRenewalCycleCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        LegacyRenewalCycleCodeLengthRule rule = new LegacyRenewalCycleCodeLengthRule(3600);
        LegacyRenewalCycle item = LegacyRenewalCycles.newLegacyRenewalCycle("x", "y");
        item.setCode("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
