package com.acme.finance.investor.fund.summary;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FundSummaryChannelLengthRuleTest {
    @Test
    void flagsALongChannel() {
        FundSummaryChannelLengthRule rule = new FundSummaryChannelLengthRule(80);
        FundSummary item = FundSummaries.newFundSummary("x", "y");
        item.setChannel("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setChannel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
