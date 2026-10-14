package com.acme.finance.credit.covenant.audit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BatchedCovenantNoticeRequiredTimezoneRuleTest {
    @Test
    void flagsABlankTimezone() {
        BatchedCovenantNoticeRequiredTimezoneRule rule = new BatchedCovenantNoticeRequiredTimezoneRule("batched covenant notice needs a value");
        BatchedCovenantNotice item = BatchedCovenantNotices.newBatchedCovenantNotice("", "");
        item.setTimezone("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
