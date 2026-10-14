package com.acme.finance.revrec.standaloneprice.pricequota;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PrimaryStandalonePriceReviewRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        PrimaryStandalonePriceReviewRequiredCodeRule rule = new PrimaryStandalonePriceReviewRequiredCodeRule("primary standalone price review needs an entry");
        PrimaryStandalonePriceReview item = PrimaryStandalonePriceReviews.newPrimaryStandalonePriceReview("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
