package com.acme.finance.investor.distribution.distributionmanifest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DistributionQuotaRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        DistributionQuotaRequiredLabelRule rule = new DistributionQuotaRequiredLabelRule("distribution quota needs a value");
        DistributionQuota item = DistributionQuotas.newDistributionQuota("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
