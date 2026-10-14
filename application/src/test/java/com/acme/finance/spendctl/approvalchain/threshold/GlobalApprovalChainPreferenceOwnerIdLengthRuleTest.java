package com.acme.finance.spendctl.approvalchain.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class GlobalApprovalChainPreferenceOwnerIdLengthRuleTest {
    @Test
    void flagsALongOwnerId() {
        GlobalApprovalChainPreferenceOwnerIdLengthRule rule = new GlobalApprovalChainPreferenceOwnerIdLengthRule(255);
        GlobalApprovalChainPreference item = GlobalApprovalChainPreferences.newGlobalApprovalChainPreference("x", "y");
        item.setOwnerId("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setOwnerId("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
