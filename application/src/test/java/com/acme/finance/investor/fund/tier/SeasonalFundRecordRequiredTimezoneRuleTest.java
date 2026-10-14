package com.acme.finance.investor.fund.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SeasonalFundRecordRequiredTimezoneRuleTest {
    @Test
    void flagsABlankTimezone() {
        SeasonalFundRecordRequiredTimezoneRule rule = new SeasonalFundRecordRequiredTimezoneRule("seasonal fund record needs this field");
        SeasonalFundRecord item = SeasonalFundRecords.newSeasonalFundRecord("", "");
        item.setTimezone("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
