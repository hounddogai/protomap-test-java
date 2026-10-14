package com.acme.finance.spendctl.approvalchain.threshold;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class GlobalApprovalChainPreferenceVersionRangeRuleTest {
    @Test
    void flagsValuesAboveVersion() {
        GlobalApprovalChainPreferenceVersionRangeRule rule = new GlobalApprovalChainPreferenceVersionRangeRule(80, 80);
        GlobalApprovalChainPreference item = GlobalApprovalChainPreferences.newGlobalApprovalChainPreference("x", "y");
        item.setVersion(81);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
