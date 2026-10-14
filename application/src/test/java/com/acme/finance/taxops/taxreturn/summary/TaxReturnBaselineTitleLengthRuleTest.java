package com.acme.finance.taxops.taxreturn.summary;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TaxReturnBaselineTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        TaxReturnBaselineTitleLengthRule rule = new TaxReturnBaselineTitleLengthRule(86400);
        TaxReturnBaseline item = TaxReturnBaselines.newTaxReturnBaseline("x", "y");
        item.setTitle("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
