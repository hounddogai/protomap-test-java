package com.acme.finance.investor.distribution.distributionmanifest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DistributionQuotaRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        DistributionQuotaRequiredCodeRule rule = new DistributionQuotaRequiredCodeRule("distribution quota needs an entry");
        DistributionQuota item = DistributionQuotas.newDistributionQuota("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
