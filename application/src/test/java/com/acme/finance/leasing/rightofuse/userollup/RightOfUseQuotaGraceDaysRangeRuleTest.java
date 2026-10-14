package com.acme.finance.leasing.rightofuse.userollup;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RightOfUseQuotaGraceDaysRangeRuleTest {
    @Test
    void flagsValuesAboveGraceDays() {
        RightOfUseQuotaGraceDaysRangeRule rule = new RightOfUseQuotaGraceDaysRangeRule(86400, 86400);
        RightOfUseQuota item = RightOfUseQuotas.newRightOfUseQuota("x", "y");
        item.setGraceDays(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
