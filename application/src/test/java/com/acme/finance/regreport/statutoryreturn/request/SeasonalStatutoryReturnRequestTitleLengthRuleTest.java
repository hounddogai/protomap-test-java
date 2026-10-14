package com.acme.finance.regreport.statutoryreturn.request;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SeasonalStatutoryReturnRequestTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        SeasonalStatutoryReturnRequestTitleLengthRule rule = new SeasonalStatutoryReturnRequestTitleLengthRule(86400);
        SeasonalStatutoryReturnRequest item = SeasonalStatutoryReturnRequests.newSeasonalStatutoryReturnRequest("x", "y");
        item.setTitle("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
