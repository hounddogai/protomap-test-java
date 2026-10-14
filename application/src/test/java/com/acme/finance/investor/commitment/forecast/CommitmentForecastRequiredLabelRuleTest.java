package com.acme.finance.investor.commitment.forecast;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CommitmentForecastRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        CommitmentForecastRequiredLabelRule rule = new CommitmentForecastRequiredLabelRule("commitment forecast needs this field");
        CommitmentForecast item = CommitmentForecasts.newCommitmentForecast("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
