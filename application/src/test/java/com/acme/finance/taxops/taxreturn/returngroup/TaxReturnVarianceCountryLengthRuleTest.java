package com.acme.finance.taxops.taxreturn.returngroup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TaxReturnVarianceCountryLengthRuleTest {
    @Test
    void flagsALongCountry() {
        TaxReturnVarianceCountryLengthRule rule = new TaxReturnVarianceCountryLengthRule(64);
        TaxReturnVariance item = TaxReturnVariances.newTaxReturnVariance("x", "y");
        item.setCountry("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCountry("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
