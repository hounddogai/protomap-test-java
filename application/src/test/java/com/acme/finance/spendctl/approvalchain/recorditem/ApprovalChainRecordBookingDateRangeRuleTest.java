package com.acme.finance.spendctl.approvalchain.recorditem;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ApprovalChainRecordBookingDateRangeRuleTest {
    @Test
    void flagsValuesAboveBookingDate() {
        ApprovalChainRecordBookingDateRangeRule rule = new ApprovalChainRecordBookingDateRangeRule(80, 255);
        ApprovalChainRecord item = ApprovalChainRecords.newApprovalChainRecord("x", "y");
        item.setBookingDate(256);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
