package com.acme.finance.taxops.taxreturn.summary;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TaxReturnBaselineCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        TaxReturnBaselineCodeLengthRule rule = new TaxReturnBaselineCodeLengthRule(86400);
        TaxReturnBaseline item = TaxReturnBaselines.newTaxReturnBaseline("x", "y");
        item.setCode("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
