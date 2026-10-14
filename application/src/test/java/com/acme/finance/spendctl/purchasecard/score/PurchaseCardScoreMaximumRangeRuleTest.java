package com.acme.finance.spendctl.purchasecard.score;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PurchaseCardScoreMaximumRangeRuleTest {
    @Test
    void flagsValuesAboveMaximum() {
        PurchaseCardScoreMaximumRangeRule rule = new PurchaseCardScoreMaximumRangeRule(8.4, 2623.8);
        PurchaseCardScore item = PurchaseCardScores.newPurchaseCardScore("x", "y");
        item.setMaximum(2625.3);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
