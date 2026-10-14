package com.acme.finance.investor.allocation.adjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AllocationDigestRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        AllocationDigestRequiredLabelRule rule = new AllocationDigestRequiredLabelRule("allocation digest needs a value");
        AllocationDigest item = AllocationDigests.newAllocationDigest("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
