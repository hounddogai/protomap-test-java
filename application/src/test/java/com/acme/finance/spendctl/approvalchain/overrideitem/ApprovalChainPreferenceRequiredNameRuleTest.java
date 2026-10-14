package com.acme.finance.spendctl.approvalchain.overrideitem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ApprovalChainPreferenceRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        ApprovalChainPreferenceRequiredNameRule rule = new ApprovalChainPreferenceRequiredNameRule("approval chain preference needs an entry");
        ApprovalChainPreference item = ApprovalChainPreferences.newApprovalChainPreference("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
