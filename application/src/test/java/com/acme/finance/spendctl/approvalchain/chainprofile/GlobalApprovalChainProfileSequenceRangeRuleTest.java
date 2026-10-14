package com.acme.finance.spendctl.approvalchain.chainprofile;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class GlobalApprovalChainProfileSequenceRangeRuleTest {
    @Test
    void flagsValuesAboveSequence() {
        GlobalApprovalChainProfileSequenceRangeRule rule = new GlobalApprovalChainProfileSequenceRangeRule(32, 32);
        GlobalApprovalChainProfile item = GlobalApprovalChainProfiles.newGlobalApprovalChainProfile("x", "y");
        item.setSequence(33);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
