package com.acme.finance.spendctl.approvalchain.profile;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ApprovalChainThresholdFiscalPeriodLengthRuleTest {
    @Test
    void flagsALongFiscalPeriod() {
        ApprovalChainThresholdFiscalPeriodLengthRule rule = new ApprovalChainThresholdFiscalPeriodLengthRule(86400);
        ApprovalChainThreshold item = ApprovalChainThresholds.newApprovalChainThreshold("x", "y");
        item.setFiscalPeriod("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setFiscalPeriod("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
