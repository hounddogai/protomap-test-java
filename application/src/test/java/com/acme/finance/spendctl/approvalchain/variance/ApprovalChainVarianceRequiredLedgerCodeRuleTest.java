package com.acme.finance.spendctl.approvalchain.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ApprovalChainVarianceRequiredLedgerCodeRuleTest {
    @Test
    void flagsABlankLedgerCode() {
        ApprovalChainVarianceRequiredLedgerCodeRule rule = new ApprovalChainVarianceRequiredLedgerCodeRule("approval chain variance needs a value");
        ApprovalChainVariance item = ApprovalChainVariances.newApprovalChainVariance("", "");
        item.setLedgerCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
