package com.acme.finance.fpna.allocation.overrideitem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AllocationBundleRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        AllocationBundleRequiredLabelRule rule = new AllocationBundleRequiredLabelRule("allocation bundle needs this field");
        AllocationBundle item = AllocationBundles.newAllocationBundle("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
