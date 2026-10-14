package com.acme.finance.investor.commitment.forecast;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CommitmentForecastRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        CommitmentForecastRequiredCodeRule rule = new CommitmentForecastRequiredCodeRule("commitment forecast needs a value");
        CommitmentForecast item = CommitmentForecasts.newCommitmentForecast("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
