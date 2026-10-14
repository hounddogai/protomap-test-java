package com.acme.finance.spendctl.approvalchain.chainprofile;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class GlobalApprovalChainProfileCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        GlobalApprovalChainProfileCodeLengthRule rule = new GlobalApprovalChainProfileCodeLengthRule(86400);
        GlobalApprovalChainProfile item = GlobalApprovalChainProfiles.newGlobalApprovalChainProfile("x", "y");
        item.setCode("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
