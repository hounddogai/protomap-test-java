package com.acme.finance.investor.fund.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FundScoreRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        FundScoreRequiredTitleRule rule = new FundScoreRequiredTitleRule("fund score needs this field");
        FundScore item = FundScores.newFundScore("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
