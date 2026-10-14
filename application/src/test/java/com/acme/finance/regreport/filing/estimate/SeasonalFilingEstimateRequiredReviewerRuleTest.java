package com.acme.finance.regreport.filing.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SeasonalFilingEstimateRequiredReviewerRuleTest {
    @Test
    void flagsABlankReviewer() {
        SeasonalFilingEstimateRequiredReviewerRule rule = new SeasonalFilingEstimateRequiredReviewerRule("seasonal filing estimate needs an entry");
        SeasonalFilingEstimate item = SeasonalFilingEstimates.newSeasonalFilingEstimate("", "");
        item.setReviewer("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
