package com.acme.finance.investor.fund.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SeasonalFundRecordRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        SeasonalFundRecordRequiredTitleRule rule = new SeasonalFundRecordRequiredTitleRule("seasonal fund record needs a value");
        SeasonalFundRecord item = SeasonalFundRecords.newSeasonalFundRecord("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
