package com.acme.finance.fpna.allocation.allocationslot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CappedAllocationThresholdRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        CappedAllocationThresholdRequiredCodeRule rule = new CappedAllocationThresholdRequiredCodeRule("capped allocation threshold needs a value");
        CappedAllocationThreshold item = CappedAllocationThresholds.newCappedAllocationThreshold("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
