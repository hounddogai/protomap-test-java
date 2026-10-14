package com.acme.finance.taxops.taxreturn.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TaxReturnRecordCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        TaxReturnRecordCodeLengthRule rule = new TaxReturnRecordCodeLengthRule(255);
        TaxReturnRecord item = TaxReturnRecords.newTaxReturnRecord("x", "y");
        item.setCode("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
