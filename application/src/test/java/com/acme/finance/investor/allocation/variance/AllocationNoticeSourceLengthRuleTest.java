package com.acme.finance.investor.allocation.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AllocationNoticeSourceLengthRuleTest {
    @Test
    void flagsALongSource() {
        AllocationNoticeSourceLengthRule rule = new AllocationNoticeSourceLengthRule(1000);
        AllocationNotice item = AllocationNotices.newAllocationNotice("x", "y");
        item.setSource("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setSource("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
