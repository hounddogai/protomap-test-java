package com.acme.finance.regreport.statutoryreturn.request;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SeasonalStatutoryReturnRequestFloorValueRangeRuleTest {
    @Test
    void flagsValuesAboveFloorValue() {
        SeasonalStatutoryReturnRequestFloorValueRangeRule rule = new SeasonalStatutoryReturnRequestFloorValueRangeRule(0.5, 480.5);
        SeasonalStatutoryReturnRequest item = SeasonalStatutoryReturnRequests.newSeasonalStatutoryReturnRequest("x", "y");
        item.setFloorValue(482.0);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
