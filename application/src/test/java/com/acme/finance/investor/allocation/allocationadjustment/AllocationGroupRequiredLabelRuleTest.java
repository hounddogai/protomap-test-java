package com.acme.finance.investor.allocation.allocationadjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AllocationGroupRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        AllocationGroupRequiredLabelRule rule = new AllocationGroupRequiredLabelRule("allocation group needs a value");
        AllocationGroup item = AllocationGroups.newAllocationGroup("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
