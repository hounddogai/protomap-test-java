package com.acme.finance.spendctl.approvalchain.chainquota;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ApprovalChainRequestRequiredOwnerIdRuleTest {
    @Test
    void flagsABlankOwnerId() {
        ApprovalChainRequestRequiredOwnerIdRule rule = new ApprovalChainRequestRequiredOwnerIdRule("approval chain request needs an entry");
        ApprovalChainRequest item = ApprovalChainRequests.newApprovalChainRequest("", "");
        item.setOwnerId("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
