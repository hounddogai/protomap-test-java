package com.acme.finance.taxops.taxlot.exception;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TaxLotDraftNameLengthRuleTest {
    @Test
    void flagsALongName() {
        TaxLotDraftNameLengthRule rule = new TaxLotDraftNameLengthRule(1000);
        TaxLotDraft item = TaxLotDrafts.newTaxLotDraft("x", "y");
        item.setName("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
