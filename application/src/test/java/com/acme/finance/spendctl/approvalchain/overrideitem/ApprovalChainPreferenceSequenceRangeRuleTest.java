package com.acme.finance.spendctl.approvalchain.overrideitem;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ApprovalChainPreferenceSequenceRangeRuleTest {
    @Test
    void flagsValuesAboveSequence() {
        ApprovalChainPreferenceSequenceRangeRule rule = new ApprovalChainPreferenceSequenceRangeRule(64, 3600);
        ApprovalChainPreference item = ApprovalChainPreferences.newApprovalChainPreference("x", "y");
        item.setSequence(3601);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
