package com.acme.finance.leasing.amortization.notice;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AmortizationNoticeApprovalLimitRangeRuleTest {
    @Test
    void flagsValuesAboveApprovalLimit() {
        AmortizationNoticeApprovalLimitRangeRule rule = new AmortizationNoticeApprovalLimitRangeRule(4.7, 3920.3);
        AmortizationNotice item = AmortizationNotices.newAmortizationNotice("x", "y");
        item.setApprovalLimit(3921.8);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
