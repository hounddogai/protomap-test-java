package com.acme.finance.fpna.allocation.overrideitem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AllocationOverrideContactEmailLengthRuleTest {
    @Test
    void flagsALongContactEmail() {
        AllocationOverrideContactEmailLengthRule rule = new AllocationOverrideContactEmailLengthRule(32);
        AllocationOverride item = AllocationOverrides.newAllocationOverride("x", "y");
        item.setContactEmail("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setContactEmail("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
