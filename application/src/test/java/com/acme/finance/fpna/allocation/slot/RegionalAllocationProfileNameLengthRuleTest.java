package com.acme.finance.fpna.allocation.slot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RegionalAllocationProfileNameLengthRuleTest {
    @Test
    void flagsALongName() {
        RegionalAllocationProfileNameLengthRule rule = new RegionalAllocationProfileNameLengthRule(1000);
        RegionalAllocationProfile item = RegionalAllocationProfiles.newRegionalAllocationProfile("x", "y");
        item.setName("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
