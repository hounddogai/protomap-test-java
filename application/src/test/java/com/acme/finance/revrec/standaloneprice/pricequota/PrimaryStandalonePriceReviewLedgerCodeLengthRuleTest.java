package com.acme.finance.revrec.standaloneprice.pricequota;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PrimaryStandalonePriceReviewLedgerCodeLengthRuleTest {
    @Test
    void flagsALongLedgerCode() {
        PrimaryStandalonePriceReviewLedgerCodeLengthRule rule = new PrimaryStandalonePriceReviewLedgerCodeLengthRule(255);
        PrimaryStandalonePriceReview item = PrimaryStandalonePriceReviews.newPrimaryStandalonePriceReview("x", "y");
        item.setLedgerCode("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLedgerCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
