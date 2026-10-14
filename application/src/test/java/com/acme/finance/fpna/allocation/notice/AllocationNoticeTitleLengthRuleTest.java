package com.acme.finance.fpna.allocation.notice;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AllocationNoticeTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        AllocationNoticeTitleLengthRule rule = new AllocationNoticeTitleLengthRule(1000);
        AllocationNotice item = AllocationNotices.newAllocationNotice("x", "y");
        item.setTitle("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
