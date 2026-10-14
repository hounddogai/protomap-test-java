package com.acme.finance.spendctl.purchasecard.score;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PurchaseCardScoreExternalRefLengthRuleTest {
    @Test
    void flagsALongExternalRef() {
        PurchaseCardScoreExternalRefLengthRule rule = new PurchaseCardScoreExternalRefLengthRule(120);
        PurchaseCardScore item = PurchaseCardScores.newPurchaseCardScore("x", "y");
        item.setExternalRef("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setExternalRef("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
