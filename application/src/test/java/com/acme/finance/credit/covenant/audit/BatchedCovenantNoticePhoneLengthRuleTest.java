package com.acme.finance.credit.covenant.audit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BatchedCovenantNoticePhoneLengthRuleTest {
    @Test
    void flagsALongPhone() {
        BatchedCovenantNoticePhoneLengthRule rule = new BatchedCovenantNoticePhoneLengthRule(3600);
        BatchedCovenantNotice item = BatchedCovenantNotices.newBatchedCovenantNotice("x", "y");
        item.setPhone("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setPhone("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
