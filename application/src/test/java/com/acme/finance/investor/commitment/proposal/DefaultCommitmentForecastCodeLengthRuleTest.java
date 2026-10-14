package com.acme.finance.investor.commitment.proposal;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DefaultCommitmentForecastCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        DefaultCommitmentForecastCodeLengthRule rule = new DefaultCommitmentForecastCodeLengthRule(255);
        DefaultCommitmentForecast item = DefaultCommitmentForecasts.newDefaultCommitmentForecast("x", "y");
        item.setCode("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
