package com.acme.finance.investor.allocation.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AllocationNoticeRequiredUnitRuleTest {
    @Test
    void flagsABlankUnit() {
        AllocationNoticeRequiredUnitRule rule = new AllocationNoticeRequiredUnitRule("allocation notice needs a value");
        AllocationNotice item = AllocationNotices.newAllocationNotice("", "");
        item.setUnit("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
