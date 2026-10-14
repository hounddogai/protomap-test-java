package com.acme.finance.revrec.standaloneprice.estimate;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StandalonePriceTemplateBookingDateRangeRuleTest {
    @Test
    void flagsValuesAboveBookingDate() {
        StandalonePriceTemplateBookingDateRangeRule rule = new StandalonePriceTemplateBookingDateRangeRule(16, 255);
        StandalonePriceTemplate item = StandalonePriceTemplates.newStandalonePriceTemplate("x", "y");
        item.setBookingDate(256);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
