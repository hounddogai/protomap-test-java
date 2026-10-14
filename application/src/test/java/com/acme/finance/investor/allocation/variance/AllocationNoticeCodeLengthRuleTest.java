package com.acme.finance.investor.allocation.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AllocationNoticeCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        AllocationNoticeCodeLengthRule rule = new AllocationNoticeCodeLengthRule(255);
        AllocationNotice item = AllocationNotices.newAllocationNotice("x", "y");
        item.setCode("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
