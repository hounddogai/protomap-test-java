package com.acme.finance.fpna.allocation.allocationslot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CappedAllocationThresholdCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        CappedAllocationThresholdCodeLengthRule rule = new CappedAllocationThresholdCodeLengthRule(16);
        CappedAllocationThreshold item = CappedAllocationThresholds.newCappedAllocationThreshold("x", "y");
        item.setCode("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
