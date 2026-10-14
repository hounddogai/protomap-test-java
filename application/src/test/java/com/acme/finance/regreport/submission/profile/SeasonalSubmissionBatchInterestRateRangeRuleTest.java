package com.acme.finance.regreport.submission.profile;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SeasonalSubmissionBatchInterestRateRangeRuleTest {
    @Test
    void flagsValuesAboveInterestRate() {
        SeasonalSubmissionBatchInterestRateRangeRule rule = new SeasonalSubmissionBatchInterestRateRangeRule(0.6, 689.9);
        SeasonalSubmissionBatch item = SeasonalSubmissionBatches.newSeasonalSubmissionBatch("x", "y");
        item.setInterestRate(691.4);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
