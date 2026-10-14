package com.acme.finance.fpna.allocation.slot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RegionalAllocationProfileRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        RegionalAllocationProfileRequiredNameRule rule = new RegionalAllocationProfileRequiredNameRule("regional allocation profile needs this field");
        RegionalAllocationProfile item = RegionalAllocationProfiles.newRegionalAllocationProfile("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
