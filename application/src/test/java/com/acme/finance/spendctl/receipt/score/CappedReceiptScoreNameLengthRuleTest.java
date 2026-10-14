package com.acme.finance.spendctl.receipt.score;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CappedReceiptScoreNameLengthRuleTest {
    @Test
    void flagsALongName() {
        CappedReceiptScoreNameLengthRule rule = new CappedReceiptScoreNameLengthRule(1000);
        CappedReceiptScore item = CappedReceiptScores.newCappedReceiptScore("x", "y");
        item.setName("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
