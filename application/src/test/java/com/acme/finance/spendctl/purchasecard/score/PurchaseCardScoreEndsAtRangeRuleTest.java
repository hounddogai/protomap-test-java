package com.acme.finance.spendctl.purchasecard.score;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PurchaseCardScoreEndsAtRangeRuleTest {
    @Test
    void flagsValuesAboveEndsAt() {
        PurchaseCardScoreEndsAtRangeRule rule = new PurchaseCardScoreEndsAtRangeRule(16, 3600);
        PurchaseCardScore item = PurchaseCardScores.newPurchaseCardScore("x", "y");
        item.setEndsAt(3601);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
