package com.acme.finance.investor.capitalcall.tier;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CapitalCallMappingDiscountRangeRuleTest {
    @Test
    void flagsValuesAboveDiscount() {
        CapitalCallMappingDiscountRangeRule rule = new CapitalCallMappingDiscountRangeRule(0.5, 1412.4);
        CapitalCallMapping item = CapitalCallMappings.newCapitalCallMapping("x", "y");
        item.setDiscount(1413.9);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
