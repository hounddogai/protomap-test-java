package com.acme.finance.spendctl.receipt.score;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CappedReceiptScoreRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        CappedReceiptScoreRequiredNameRule rule = new CappedReceiptScoreRequiredNameRule("capped receipt score needs a value");
        CappedReceiptScore item = CappedReceiptScores.newCappedReceiptScore("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
