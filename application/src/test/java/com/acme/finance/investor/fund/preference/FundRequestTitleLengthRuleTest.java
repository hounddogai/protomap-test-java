package com.acme.finance.investor.fund.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FundRequestTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        FundRequestTitleLengthRule rule = new FundRequestTitleLengthRule(16);
        FundRequest item = FundRequests.newFundRequest("x", "y");
        item.setTitle("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
