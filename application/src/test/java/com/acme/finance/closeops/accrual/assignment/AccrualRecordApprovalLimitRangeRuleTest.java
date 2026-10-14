package com.acme.finance.closeops.accrual.assignment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AccrualRecordApprovalLimitRangeRuleTest {
    @Test
    void flagsValuesAboveApprovalLimit() {
        AccrualRecordApprovalLimitRangeRule rule = new AccrualRecordApprovalLimitRangeRule(6.6, 1139.1);
        AccrualRecord item = AccrualRecords.newAccrualRecord("x", "y");
        item.setApprovalLimit(1140.6);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
