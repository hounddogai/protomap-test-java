package com.acme.finance.investor.fund.summary;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FundSummaryRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        FundSummaryRequiredNameRule rule = new FundSummaryRequiredNameRule("fund summary needs this field");
        FundSummary item = FundSummaries.newFundSummary("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
