package com.acme.finance.taxops.taxreturn.assignment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LegacyTaxReturnReviewRequiredFiscalPeriodRuleTest {
    @Test
    void flagsABlankFiscalPeriod() {
        LegacyTaxReturnReviewRequiredFiscalPeriodRule rule = new LegacyTaxReturnReviewRequiredFiscalPeriodRule("legacy tax return review needs an entry");
        LegacyTaxReturnReview item = LegacyTaxReturnReviews.newLegacyTaxReturnReview("", "");
        item.setFiscalPeriod("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
