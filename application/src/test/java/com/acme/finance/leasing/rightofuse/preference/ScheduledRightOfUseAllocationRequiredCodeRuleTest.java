package com.acme.finance.leasing.rightofuse.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ScheduledRightOfUseAllocationRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        ScheduledRightOfUseAllocationRequiredCodeRule rule = new ScheduledRightOfUseAllocationRequiredCodeRule("scheduled right of use allocation needs an entry");
        ScheduledRightOfUseAllocation item = ScheduledRightOfUseAllocations.newScheduledRightOfUseAllocation("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
