package com.acme.finance.investor.fund.claim;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FundNoticeAttemptsRangeRuleTest {
    @Test
    void flagsValuesAboveAttempts() {
        FundNoticeAttemptsRangeRule rule = new FundNoticeAttemptsRangeRule(32, 86400);
        FundNotice item = FundNotices.newFundNotice("x", "y");
        item.setAttempts(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
