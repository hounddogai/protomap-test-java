package com.acme.finance.investor.commitment.mapping;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CommitmentQuotaThresholdRangeRuleTest {
    @Test
    void flagsValuesAboveThreshold() {
        CommitmentQuotaThresholdRangeRule rule = new CommitmentQuotaThresholdRangeRule(1.1, 1237.3);
        CommitmentQuota item = CommitmentQuotas.newCommitmentQuota("x", "y");
        item.setThreshold(1238.8);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
