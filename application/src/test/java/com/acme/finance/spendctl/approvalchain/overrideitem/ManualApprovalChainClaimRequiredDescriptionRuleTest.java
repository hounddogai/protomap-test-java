package com.acme.finance.spendctl.approvalchain.overrideitem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ManualApprovalChainClaimRequiredDescriptionRuleTest {
    @Test
    void flagsABlankDescription() {
        ManualApprovalChainClaimRequiredDescriptionRule rule = new ManualApprovalChainClaimRequiredDescriptionRule("manual approval chain claim needs this field");
        ManualApprovalChainClaim item = ManualApprovalChainClaims.newManualApprovalChainClaim("", "");
        item.setDescription("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
