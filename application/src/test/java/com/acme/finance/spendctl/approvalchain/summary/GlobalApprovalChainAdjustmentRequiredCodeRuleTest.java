package com.acme.finance.spendctl.approvalchain.summary;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class GlobalApprovalChainAdjustmentRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        GlobalApprovalChainAdjustmentRequiredCodeRule rule = new GlobalApprovalChainAdjustmentRequiredCodeRule("global approval chain adjustment needs an entry");
        GlobalApprovalChainAdjustment item = GlobalApprovalChainAdjustments.newGlobalApprovalChainAdjustment("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
