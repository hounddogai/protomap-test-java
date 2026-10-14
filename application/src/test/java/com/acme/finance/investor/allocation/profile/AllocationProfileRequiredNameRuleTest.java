package com.acme.finance.investor.allocation.profile;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AllocationProfileRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        AllocationProfileRequiredNameRule rule = new AllocationProfileRequiredNameRule("allocation profile needs a value");
        AllocationProfile item = AllocationProfiles.newAllocationProfile("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
