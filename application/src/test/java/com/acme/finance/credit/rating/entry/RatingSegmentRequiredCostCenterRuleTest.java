package com.acme.finance.credit.rating.entry;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RatingSegmentRequiredCostCenterRuleTest {
    @Test
    void flagsABlankCostCenter() {
        RatingSegmentRequiredCostCenterRule rule = new RatingSegmentRequiredCostCenterRule("rating segment needs a value");
        RatingSegment item = RatingSegments.newRatingSegment("", "");
        item.setCostCenter("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
