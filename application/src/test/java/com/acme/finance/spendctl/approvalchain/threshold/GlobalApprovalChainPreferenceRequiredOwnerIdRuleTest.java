package com.acme.finance.spendctl.approvalchain.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class GlobalApprovalChainPreferenceRequiredOwnerIdRuleTest {
    @Test
    void flagsABlankOwnerId() {
        GlobalApprovalChainPreferenceRequiredOwnerIdRule rule = new GlobalApprovalChainPreferenceRequiredOwnerIdRule("global approval chain preference needs an entry");
        GlobalApprovalChainPreference item = GlobalApprovalChainPreferences.newGlobalApprovalChainPreference("", "");
        item.setOwnerId("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
