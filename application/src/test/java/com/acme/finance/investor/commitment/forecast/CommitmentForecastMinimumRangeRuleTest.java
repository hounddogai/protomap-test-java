package com.acme.finance.investor.commitment.forecast;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CommitmentForecastMinimumRangeRuleTest {
    @Test
    void flagsValuesAboveMinimum() {
        CommitmentForecastMinimumRangeRule rule = new CommitmentForecastMinimumRangeRule(7.3, 1072.8);
        CommitmentForecast item = CommitmentForecasts.newCommitmentForecast("x", "y");
        item.setMinimum(1074.3);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
