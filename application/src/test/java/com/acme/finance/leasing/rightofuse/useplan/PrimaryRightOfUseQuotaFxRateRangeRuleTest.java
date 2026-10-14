package com.acme.finance.leasing.rightofuse.useplan;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PrimaryRightOfUseQuotaFxRateRangeRuleTest {
    @Test
    void flagsValuesAboveFxRate() {
        PrimaryRightOfUseQuotaFxRateRangeRule rule = new PrimaryRightOfUseQuotaFxRateRangeRule(1.5, 873.6);
        PrimaryRightOfUseQuota item = PrimaryRightOfUseQuotas.newPrimaryRightOfUseQuota("x", "y");
        item.setFxRate(875.1);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
