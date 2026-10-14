package com.acme.finance.taxops.taxreturn.recorditem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TaxReturnDraftTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        TaxReturnDraftTitleLengthRule rule = new TaxReturnDraftTitleLengthRule(1000);
        TaxReturnDraft item = TaxReturnDrafts.newTaxReturnDraft("x", "y");
        item.setTitle("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
