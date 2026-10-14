package com.acme.finance.investor.commitment.forecast;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CommitmentForecastRetriesRangeRuleTest {
    @Test
    void flagsValuesAboveRetries() {
        CommitmentForecastRetriesRangeRule rule = new CommitmentForecastRetriesRangeRule(120, 3600);
        CommitmentForecast item = CommitmentForecasts.newCommitmentForecast("x", "y");
        item.setRetries(3601);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
