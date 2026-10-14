package com.acme.finance.investor.commitment.quota;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SeasonalCommitmentQuotaLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        SeasonalCommitmentQuotaLabelLengthRule rule = new SeasonalCommitmentQuotaLabelLengthRule(80);
        SeasonalCommitmentQuota item = SeasonalCommitmentQuotas.newSeasonalCommitmentQuota("x", "y");
        item.setLabel("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
