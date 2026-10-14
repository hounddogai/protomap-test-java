package com.acme.finance.investor.commitment.quota;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SeasonalCommitmentQuotaCountryLengthRuleTest {
    @Test
    void flagsALongCountry() {
        SeasonalCommitmentQuotaCountryLengthRule rule = new SeasonalCommitmentQuotaCountryLengthRule(32);
        SeasonalCommitmentQuota item = SeasonalCommitmentQuotas.newSeasonalCommitmentQuota("x", "y");
        item.setCountry("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCountry("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
