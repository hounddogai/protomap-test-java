package com.acme.finance.investor.commitment.quota;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SeasonalCommitmentQuotaEntityCodeLengthRuleTest {
    @Test
    void flagsALongEntityCode() {
        SeasonalCommitmentQuotaEntityCodeLengthRule rule = new SeasonalCommitmentQuotaEntityCodeLengthRule(80);
        SeasonalCommitmentQuota item = SeasonalCommitmentQuotas.newSeasonalCommitmentQuota("x", "y");
        item.setEntityCode("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setEntityCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
