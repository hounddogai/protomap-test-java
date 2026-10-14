package com.acme.finance.spendctl.approvalchain.overrideitem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ApprovalChainPreferenceRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        ApprovalChainPreferenceRequiredCodeRule rule = new ApprovalChainPreferenceRequiredCodeRule("approval chain preference needs this field");
        ApprovalChainPreference item = ApprovalChainPreferences.newApprovalChainPreference("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
