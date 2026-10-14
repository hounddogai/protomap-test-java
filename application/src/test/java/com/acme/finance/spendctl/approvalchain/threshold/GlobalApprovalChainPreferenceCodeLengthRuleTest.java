package com.acme.finance.spendctl.approvalchain.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class GlobalApprovalChainPreferenceCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        GlobalApprovalChainPreferenceCodeLengthRule rule = new GlobalApprovalChainPreferenceCodeLengthRule(80);
        GlobalApprovalChainPreference item = GlobalApprovalChainPreferences.newGlobalApprovalChainPreference("x", "y");
        item.setCode("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
