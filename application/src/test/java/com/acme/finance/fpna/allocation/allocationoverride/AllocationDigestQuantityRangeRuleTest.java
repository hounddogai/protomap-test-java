package com.acme.finance.fpna.allocation.allocationoverride;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AllocationDigestQuantityRangeRuleTest {
    @Test
    void flagsValuesAboveQuantity() {
        AllocationDigestQuantityRangeRule rule = new AllocationDigestQuantityRangeRule(1000, 86400);
        AllocationDigest item = AllocationDigests.newAllocationDigest("x", "y");
        item.setQuantity(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
