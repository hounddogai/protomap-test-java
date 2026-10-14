package com.acme.finance.spendctl.approvalchain.recorditem;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ApprovalChainRecordApprovalLimitRangeRuleTest {
    @Test
    void flagsValuesAboveApprovalLimit() {
        ApprovalChainRecordApprovalLimitRangeRule rule = new ApprovalChainRecordApprovalLimitRangeRule(4.2, 2405.8);
        ApprovalChainRecord item = ApprovalChainRecords.newApprovalChainRecord("x", "y");
        item.setApprovalLimit(2407.3);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
