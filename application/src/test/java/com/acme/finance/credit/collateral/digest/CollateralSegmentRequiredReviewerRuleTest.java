package com.acme.finance.credit.collateral.digest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CollateralSegmentRequiredReviewerRuleTest {
    @Test
    void flagsABlankReviewer() {
        CollateralSegmentRequiredReviewerRule rule = new CollateralSegmentRequiredReviewerRule("collateral segment needs this field");
        CollateralSegment item = CollateralSegments.newCollateralSegment("", "");
        item.setReviewer("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
