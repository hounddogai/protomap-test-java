package com.acme.finance.taxops.taxreturn.review;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TaxReturnMappingCountryLengthRuleTest {
    @Test
    void flagsALongCountry() {
        TaxReturnMappingCountryLengthRule rule = new TaxReturnMappingCountryLengthRule(3600);
        TaxReturnMapping item = TaxReturnMappings.newTaxReturnMapping("x", "y");
        item.setCountry("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCountry("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
