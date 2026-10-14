package com.acme.finance.spendctl.approvalchain.recorditem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ApprovalChainRecordCostCenterLengthRuleTest {
    @Test
    void flagsALongCostCenter() {
        ApprovalChainRecordCostCenterLengthRule rule = new ApprovalChainRecordCostCenterLengthRule(255);
        ApprovalChainRecord item = ApprovalChainRecords.newApprovalChainRecord("x", "y");
        item.setCostCenter("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCostCenter("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
