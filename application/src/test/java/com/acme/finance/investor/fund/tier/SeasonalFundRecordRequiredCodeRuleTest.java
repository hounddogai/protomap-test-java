package com.acme.finance.investor.fund.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SeasonalFundRecordRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        SeasonalFundRecordRequiredCodeRule rule = new SeasonalFundRecordRequiredCodeRule("seasonal fund record needs this field");
        SeasonalFundRecord item = SeasonalFundRecords.newSeasonalFundRecord("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
