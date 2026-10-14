package com.acme.finance.investor.distribution.distributionmanifest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DistributionQuotaSummaryLengthRuleTest {
    @Test
    void flagsALongSummary() {
        DistributionQuotaSummaryLengthRule rule = new DistributionQuotaSummaryLengthRule(32);
        DistributionQuota item = DistributionQuotas.newDistributionQuota("x", "y");
        item.setSummary("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setSummary("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
