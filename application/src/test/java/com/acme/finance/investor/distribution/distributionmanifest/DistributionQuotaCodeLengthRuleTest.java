package com.acme.finance.investor.distribution.distributionmanifest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DistributionQuotaCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        DistributionQuotaCodeLengthRule rule = new DistributionQuotaCodeLengthRule(32);
        DistributionQuota item = DistributionQuotas.newDistributionQuota("x", "y");
        item.setCode("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
