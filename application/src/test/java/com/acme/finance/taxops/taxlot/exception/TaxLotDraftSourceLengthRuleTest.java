package com.acme.finance.taxops.taxlot.exception;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TaxLotDraftSourceLengthRuleTest {
    @Test
    void flagsALongSource() {
        TaxLotDraftSourceLengthRule rule = new TaxLotDraftSourceLengthRule(1000);
        TaxLotDraft item = TaxLotDrafts.newTaxLotDraft("x", "y");
        item.setSource("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setSource("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
