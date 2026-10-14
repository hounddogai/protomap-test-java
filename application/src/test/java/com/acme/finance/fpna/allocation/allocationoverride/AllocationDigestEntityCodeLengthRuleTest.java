package com.acme.finance.fpna.allocation.allocationoverride;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AllocationDigestEntityCodeLengthRuleTest {
    @Test
    void flagsALongEntityCode() {
        AllocationDigestEntityCodeLengthRule rule = new AllocationDigestEntityCodeLengthRule(32);
        AllocationDigest item = AllocationDigests.newAllocationDigest("x", "y");
        item.setEntityCode("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setEntityCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
