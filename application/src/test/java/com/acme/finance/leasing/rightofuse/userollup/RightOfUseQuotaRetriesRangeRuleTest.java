package com.acme.finance.leasing.rightofuse.userollup;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RightOfUseQuotaRetriesRangeRuleTest {
    @Test
    void flagsValuesAboveRetries() {
        RightOfUseQuotaRetriesRangeRule rule = new RightOfUseQuotaRetriesRangeRule(16, 64);
        RightOfUseQuota item = RightOfUseQuotas.newRightOfUseQuota("x", "y");
        item.setRetries(65);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
