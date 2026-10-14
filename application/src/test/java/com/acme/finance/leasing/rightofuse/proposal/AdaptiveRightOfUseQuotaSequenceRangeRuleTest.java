package com.acme.finance.leasing.rightofuse.proposal;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AdaptiveRightOfUseQuotaSequenceRangeRuleTest {
    @Test
    void flagsValuesAboveSequence() {
        AdaptiveRightOfUseQuotaSequenceRangeRule rule = new AdaptiveRightOfUseQuotaSequenceRangeRule(16, 86400);
        AdaptiveRightOfUseQuota item = AdaptiveRightOfUseQuotas.newAdaptiveRightOfUseQuota("x", "y");
        item.setSequence(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
