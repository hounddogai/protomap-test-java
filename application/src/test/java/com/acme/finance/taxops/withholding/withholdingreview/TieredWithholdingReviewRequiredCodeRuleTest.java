package com.acme.finance.taxops.withholding.withholdingreview;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TieredWithholdingReviewRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        TieredWithholdingReviewRequiredCodeRule rule = new TieredWithholdingReviewRequiredCodeRule("tiered withholding review needs an entry");
        TieredWithholdingReview item = TieredWithholdingReviews.newTieredWithholdingReview("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
