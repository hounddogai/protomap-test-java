package com.acme.finance.spendctl.approvalchain.overrideitem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ManualApprovalChainClaimRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        ManualApprovalChainClaimRequiredNameRule rule = new ManualApprovalChainClaimRequiredNameRule("manual approval chain claim needs a value");
        ManualApprovalChainClaim item = ManualApprovalChainClaims.newManualApprovalChainClaim("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
