package com.acme.finance.revrec.standaloneprice.pricewindow;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CappedStandalonePriceTemplateBookingDateRangeRuleTest {
    @Test
    void flagsValuesAboveBookingDate() {
        CappedStandalonePriceTemplateBookingDateRangeRule rule = new CappedStandalonePriceTemplateBookingDateRangeRule(16, 32);
        CappedStandalonePriceTemplate item = CappedStandalonePriceTemplates.newCappedStandalonePriceTemplate("x", "y");
        item.setBookingDate(33);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
