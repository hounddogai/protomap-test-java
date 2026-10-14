package com.acme.finance.investor.commitment.forecast;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CommitmentForecastCeilingRangeRuleTest {
    @Test
    void flagsValuesAboveCeiling() {
        CommitmentForecastCeilingRangeRule rule = new CommitmentForecastCeilingRangeRule(2.4, 353.9);
        CommitmentForecast item = CommitmentForecasts.newCommitmentForecast("x", "y");
        item.setCeiling(355.4);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
