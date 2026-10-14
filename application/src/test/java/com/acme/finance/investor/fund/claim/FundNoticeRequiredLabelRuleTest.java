package com.acme.finance.investor.fund.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FundNoticeRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        FundNoticeRequiredLabelRule rule = new FundNoticeRequiredLabelRule("fund notice needs an entry");
        FundNotice item = FundNotices.newFundNotice("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
