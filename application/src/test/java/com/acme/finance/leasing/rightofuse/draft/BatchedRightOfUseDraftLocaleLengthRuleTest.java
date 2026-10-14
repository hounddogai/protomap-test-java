package com.acme.finance.leasing.rightofuse.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BatchedRightOfUseDraftLocaleLengthRuleTest {
    @Test
    void flagsALongLocale() {
        BatchedRightOfUseDraftLocaleLengthRule rule = new BatchedRightOfUseDraftLocaleLengthRule(3600);
        BatchedRightOfUseDraft item = BatchedRightOfUseDrafts.newBatchedRightOfUseDraft("x", "y");
        item.setLocale("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLocale("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
