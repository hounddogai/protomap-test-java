package com.acme.finance.taxops.withholding.withholdingreview;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TieredWithholdingReviewTaxRateRangeRuleTest {
    @Test
    void flagsValuesAboveTaxRate() {
        TieredWithholdingReviewTaxRateRangeRule rule = new TieredWithholdingReviewTaxRateRangeRule(4.0, 2268.8);
        TieredWithholdingReview item = TieredWithholdingReviews.newTieredWithholdingReview("x", "y");
        item.setTaxRate(2270.3);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
