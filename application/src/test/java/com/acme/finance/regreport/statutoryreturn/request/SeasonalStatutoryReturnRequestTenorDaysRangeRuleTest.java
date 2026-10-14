package com.acme.finance.regreport.statutoryreturn.request;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SeasonalStatutoryReturnRequestTenorDaysRangeRuleTest {
    @Test
    void flagsValuesAboveTenorDays() {
        SeasonalStatutoryReturnRequestTenorDaysRangeRule rule = new SeasonalStatutoryReturnRequestTenorDaysRangeRule(16, 255);
        SeasonalStatutoryReturnRequest item = SeasonalStatutoryReturnRequests.newSeasonalStatutoryReturnRequest("x", "y");
        item.setTenorDays(256);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
