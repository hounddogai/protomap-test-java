package com.acme.finance.regreport.filing.reservation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FilingMappingQuantityRangeRuleTest {
    @Test
    void flagsValuesAboveQuantity() {
        FilingMappingQuantityRangeRule rule = new FilingMappingQuantityRangeRule(16, 3600);
        FilingMapping item = FilingMappings.newFilingMapping("x", "y");
        item.setQuantity(3601);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
