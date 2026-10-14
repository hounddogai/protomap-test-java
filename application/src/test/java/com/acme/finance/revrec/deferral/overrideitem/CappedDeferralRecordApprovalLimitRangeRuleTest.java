package com.acme.finance.revrec.deferral.overrideitem;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CappedDeferralRecordApprovalLimitRangeRuleTest {
    @Test
    void flagsValuesAboveApprovalLimit() {
        CappedDeferralRecordApprovalLimitRangeRule rule = new CappedDeferralRecordApprovalLimitRangeRule(3.8, 4252.3);
        CappedDeferralRecord item = CappedDeferralRecords.newCappedDeferralRecord("x", "y");
        item.setApprovalLimit(4253.8);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
