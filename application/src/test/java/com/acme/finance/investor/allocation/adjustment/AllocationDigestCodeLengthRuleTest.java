package com.acme.finance.investor.allocation.adjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AllocationDigestCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        AllocationDigestCodeLengthRule rule = new AllocationDigestCodeLengthRule(86400);
        AllocationDigest item = AllocationDigests.newAllocationDigest("x", "y");
        item.setCode("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
