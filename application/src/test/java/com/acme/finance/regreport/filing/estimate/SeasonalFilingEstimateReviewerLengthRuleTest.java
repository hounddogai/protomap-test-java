package com.acme.finance.regreport.filing.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SeasonalFilingEstimateReviewerLengthRuleTest {
    @Test
    void flagsALongReviewer() {
        SeasonalFilingEstimateReviewerLengthRule rule = new SeasonalFilingEstimateReviewerLengthRule(16);
        SeasonalFilingEstimate item = SeasonalFilingEstimates.newSeasonalFilingEstimate("x", "y");
        item.setReviewer("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setReviewer("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
