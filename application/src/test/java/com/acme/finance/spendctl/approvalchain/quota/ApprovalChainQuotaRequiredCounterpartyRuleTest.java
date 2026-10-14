package com.acme.finance.spendctl.approvalchain.quota;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ApprovalChainQuotaRequiredCounterpartyRuleTest {
    @Test
    void flagsABlankCounterparty() {
        ApprovalChainQuotaRequiredCounterpartyRule rule = new ApprovalChainQuotaRequiredCounterpartyRule("approval chain quota needs this field");
        ApprovalChainQuota item = ApprovalChainQuotas.newApprovalChainQuota("", "");
        item.setCounterparty("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
