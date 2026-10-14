package com.acme.finance.investor.commitment.quota;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SeasonalCommitmentQuotaRetriesRangeRuleTest {
    @Test
    void flagsValuesAboveRetries() {
        SeasonalCommitmentQuotaRetriesRangeRule rule = new SeasonalCommitmentQuotaRetriesRangeRule(80, 120);
        SeasonalCommitmentQuota item = SeasonalCommitmentQuotas.newSeasonalCommitmentQuota("x", "y");
        item.setRetries(121);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
