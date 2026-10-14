package com.acme.finance.investor.commitment.recorditem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ManualCommitmentRecordCategoryLengthRuleTest {
    @Test
    void flagsALongCategory() {
        ManualCommitmentRecordCategoryLengthRule rule = new ManualCommitmentRecordCategoryLengthRule(16);
        ManualCommitmentRecord item = ManualCommitmentRecords.newManualCommitmentRecord("x", "y");
        item.setCategory("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCategory("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
