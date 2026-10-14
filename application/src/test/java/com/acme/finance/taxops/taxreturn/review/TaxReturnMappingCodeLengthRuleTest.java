package com.acme.finance.taxops.taxreturn.review;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TaxReturnMappingCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        TaxReturnMappingCodeLengthRule rule = new TaxReturnMappingCodeLengthRule(255);
        TaxReturnMapping item = TaxReturnMappings.newTaxReturnMapping("x", "y");
        item.setCode("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
