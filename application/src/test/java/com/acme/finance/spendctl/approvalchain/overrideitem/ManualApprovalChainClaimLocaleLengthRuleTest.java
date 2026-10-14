package com.acme.finance.spendctl.approvalchain.overrideitem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ManualApprovalChainClaimLocaleLengthRuleTest {
    @Test
    void flagsALongLocale() {
        ManualApprovalChainClaimLocaleLengthRule rule = new ManualApprovalChainClaimLocaleLengthRule(16);
        ManualApprovalChainClaim item = ManualApprovalChainClaims.newManualApprovalChainClaim("x", "y");
        item.setLocale("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLocale("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
