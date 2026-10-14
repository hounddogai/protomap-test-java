package com.acme.finance.fpna.allocation.allocationslot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CappedAllocationThresholdRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        CappedAllocationThresholdRequiredNameRule rule = new CappedAllocationThresholdRequiredNameRule("capped allocation threshold needs this field");
        CappedAllocationThreshold item = CappedAllocationThresholds.newCappedAllocationThreshold("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
