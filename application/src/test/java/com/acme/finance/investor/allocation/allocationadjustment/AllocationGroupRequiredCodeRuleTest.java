package com.acme.finance.investor.allocation.allocationadjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AllocationGroupRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        AllocationGroupRequiredCodeRule rule = new AllocationGroupRequiredCodeRule("allocation group needs an entry");
        AllocationGroup item = AllocationGroups.newAllocationGroup("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
