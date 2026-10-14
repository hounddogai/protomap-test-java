package com.acme.finance.investor.commitment.quota;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SeasonalCommitmentQuotaRequiredEntityCodeRuleTest {
    @Test
    void flagsABlankEntityCode() {
        SeasonalCommitmentQuotaRequiredEntityCodeRule rule = new SeasonalCommitmentQuotaRequiredEntityCodeRule("seasonal commitment quota needs a value");
        SeasonalCommitmentQuota item = SeasonalCommitmentQuotas.newSeasonalCommitmentQuota("", "");
        item.setEntityCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
