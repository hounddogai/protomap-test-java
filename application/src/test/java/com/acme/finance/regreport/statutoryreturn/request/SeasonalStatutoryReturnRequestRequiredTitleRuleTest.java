package com.acme.finance.regreport.statutoryreturn.request;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SeasonalStatutoryReturnRequestRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        SeasonalStatutoryReturnRequestRequiredTitleRule rule = new SeasonalStatutoryReturnRequestRequiredTitleRule("seasonal statutory return request needs a value");
        SeasonalStatutoryReturnRequest item = SeasonalStatutoryReturnRequests.newSeasonalStatutoryReturnRequest("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
