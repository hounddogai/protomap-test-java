package com.acme.finance.taxops.taxreturn.review;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TaxReturnMappingRequiredCountryRuleTest {
    @Test
    void flagsABlankCountry() {
        TaxReturnMappingRequiredCountryRule rule = new TaxReturnMappingRequiredCountryRule("tax return mapping needs an entry");
        TaxReturnMapping item = TaxReturnMappings.newTaxReturnMapping("", "");
        item.setCountry("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
