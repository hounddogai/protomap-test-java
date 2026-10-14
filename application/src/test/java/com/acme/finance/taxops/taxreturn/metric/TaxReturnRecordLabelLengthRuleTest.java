package com.acme.finance.taxops.taxreturn.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TaxReturnRecordLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        TaxReturnRecordLabelLengthRule rule = new TaxReturnRecordLabelLengthRule(80);
        TaxReturnRecord item = TaxReturnRecords.newTaxReturnRecord("x", "y");
        item.setLabel("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
