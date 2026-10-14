package com.acme.finance.fpna.allocation.overrideitem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AllocationBundleCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        AllocationBundleCodeLengthRule rule = new AllocationBundleCodeLengthRule(1000);
        AllocationBundle item = AllocationBundles.newAllocationBundle("x", "y");
        item.setCode("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
