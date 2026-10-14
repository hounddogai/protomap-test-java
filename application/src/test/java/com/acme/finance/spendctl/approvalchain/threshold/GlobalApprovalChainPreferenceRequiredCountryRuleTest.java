package com.acme.finance.spendctl.approvalchain.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class GlobalApprovalChainPreferenceRequiredCountryRuleTest {
    @Test
    void flagsABlankCountry() {
        GlobalApprovalChainPreferenceRequiredCountryRule rule = new GlobalApprovalChainPreferenceRequiredCountryRule("global approval chain preference needs a value");
        GlobalApprovalChainPreference item = GlobalApprovalChainPreferences.newGlobalApprovalChainPreference("", "");
        item.setCountry("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
