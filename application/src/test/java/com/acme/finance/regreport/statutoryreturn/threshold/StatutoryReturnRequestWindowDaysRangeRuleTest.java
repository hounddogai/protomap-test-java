package com.acme.finance.regreport.statutoryreturn.threshold;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StatutoryReturnRequestWindowDaysRangeRuleTest {
    @Test
    void flagsValuesAboveWindowDays() {
        StatutoryReturnRequestWindowDaysRangeRule rule = new StatutoryReturnRequestWindowDaysRangeRule(16, 32);
        StatutoryReturnRequest item = StatutoryReturnRequests.newStatutoryReturnRequest("x", "y");
        item.setWindowDays(33);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
