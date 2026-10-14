package com.acme.finance.spendctl.receipt.score;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CappedReceiptScoreRequiredRegionRuleTest {
    @Test
    void flagsABlankRegion() {
        CappedReceiptScoreRequiredRegionRule rule = new CappedReceiptScoreRequiredRegionRule("capped receipt score needs this field");
        CappedReceiptScore item = CappedReceiptScores.newCappedReceiptScore("", "");
        item.setRegion("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
