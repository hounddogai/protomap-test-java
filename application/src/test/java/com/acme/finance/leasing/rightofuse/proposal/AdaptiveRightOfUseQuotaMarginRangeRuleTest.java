package com.acme.finance.leasing.rightofuse.proposal;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AdaptiveRightOfUseQuotaMarginRangeRuleTest {
    @Test
    void flagsValuesAboveMargin() {
        AdaptiveRightOfUseQuotaMarginRangeRule rule = new AdaptiveRightOfUseQuotaMarginRangeRule(7.3, 1884.4);
        AdaptiveRightOfUseQuota item = AdaptiveRightOfUseQuotas.newAdaptiveRightOfUseQuota("x", "y");
        item.setMargin(1885.9);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
