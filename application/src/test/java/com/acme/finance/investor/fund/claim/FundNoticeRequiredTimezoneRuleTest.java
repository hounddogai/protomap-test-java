package com.acme.finance.investor.fund.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FundNoticeRequiredTimezoneRuleTest {
    @Test
    void flagsABlankTimezone() {
        FundNoticeRequiredTimezoneRule rule = new FundNoticeRequiredTimezoneRule("fund notice needs a value");
        FundNotice item = FundNotices.newFundNotice("", "");
        item.setTimezone("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
