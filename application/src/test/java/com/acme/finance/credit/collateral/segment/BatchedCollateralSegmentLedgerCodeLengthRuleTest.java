package com.acme.finance.credit.collateral.segment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BatchedCollateralSegmentLedgerCodeLengthRuleTest {
    @Test
    void flagsALongLedgerCode() {
        BatchedCollateralSegmentLedgerCodeLengthRule rule = new BatchedCollateralSegmentLedgerCodeLengthRule(32);
        BatchedCollateralSegment item = BatchedCollateralSegments.newBatchedCollateralSegment("x", "y");
        item.setLedgerCode("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLedgerCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
