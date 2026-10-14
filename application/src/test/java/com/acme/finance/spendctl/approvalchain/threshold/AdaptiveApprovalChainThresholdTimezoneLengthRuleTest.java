package com.acme.finance.spendctl.approvalchain.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AdaptiveApprovalChainThresholdTimezoneLengthRuleTest {
    @Test
    void flagsALongTimezone() {
        AdaptiveApprovalChainThresholdTimezoneLengthRule rule = new AdaptiveApprovalChainThresholdTimezoneLengthRule(1000);
        AdaptiveApprovalChainThreshold item = AdaptiveApprovalChainThresholds.newAdaptiveApprovalChainThreshold("x", "y");
        item.setTimezone("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTimezone("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
