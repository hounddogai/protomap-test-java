package com.acme.finance.fpna.allocation.overrideitem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AllocationBundleRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        AllocationBundleRequiredCodeRule rule = new AllocationBundleRequiredCodeRule("allocation bundle needs a value");
        AllocationBundle item = AllocationBundles.newAllocationBundle("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
