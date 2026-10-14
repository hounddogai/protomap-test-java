package com.acme.finance.spendctl.receipt.score;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CappedReceiptScoreRegionLengthRuleTest {
    @Test
    void flagsALongRegion() {
        CappedReceiptScoreRegionLengthRule rule = new CappedReceiptScoreRegionLengthRule(80);
        CappedReceiptScore item = CappedReceiptScores.newCappedReceiptScore("x", "y");
        item.setRegion("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setRegion("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
