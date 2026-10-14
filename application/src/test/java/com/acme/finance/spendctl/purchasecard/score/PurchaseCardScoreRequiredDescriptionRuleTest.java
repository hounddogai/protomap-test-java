package com.acme.finance.spendctl.purchasecard.score;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PurchaseCardScoreRequiredDescriptionRuleTest {
    @Test
    void flagsABlankDescription() {
        PurchaseCardScoreRequiredDescriptionRule rule = new PurchaseCardScoreRequiredDescriptionRule("purchase card score needs an entry");
        PurchaseCardScore item = PurchaseCardScores.newPurchaseCardScore("", "");
        item.setDescription("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
