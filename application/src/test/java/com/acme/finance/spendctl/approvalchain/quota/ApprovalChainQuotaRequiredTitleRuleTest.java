package com.acme.finance.spendctl.approvalchain.quota;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ApprovalChainQuotaRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        ApprovalChainQuotaRequiredTitleRule rule = new ApprovalChainQuotaRequiredTitleRule("approval chain quota needs this field");
        ApprovalChainQuota item = ApprovalChainQuotas.newApprovalChainQuota("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
