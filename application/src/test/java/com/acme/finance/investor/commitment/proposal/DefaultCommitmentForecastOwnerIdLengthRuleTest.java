package com.acme.finance.investor.commitment.proposal;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DefaultCommitmentForecastOwnerIdLengthRuleTest {
    @Test
    void flagsALongOwnerId() {
        DefaultCommitmentForecastOwnerIdLengthRule rule = new DefaultCommitmentForecastOwnerIdLengthRule(120);
        DefaultCommitmentForecast item = DefaultCommitmentForecasts.newDefaultCommitmentForecast("x", "y");
        item.setOwnerId("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setOwnerId("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
