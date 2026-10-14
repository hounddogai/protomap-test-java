package com.acme.finance.spendctl.approvalchain.recorditem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ApprovalChainRecordCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        ApprovalChainRecordCodeLengthRule rule = new ApprovalChainRecordCodeLengthRule(32);
        ApprovalChainRecord item = ApprovalChainRecords.newApprovalChainRecord("x", "y");
        item.setCode("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
