package com.acme.finance.investor.fund.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FundNoticeRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        FundNoticeRequiredCodeRule rule = new FundNoticeRequiredCodeRule("fund notice needs this field");
        FundNotice item = FundNotices.newFundNotice("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
