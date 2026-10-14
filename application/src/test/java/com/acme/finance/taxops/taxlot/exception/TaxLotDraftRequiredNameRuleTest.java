package com.acme.finance.taxops.taxlot.exception;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TaxLotDraftRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        TaxLotDraftRequiredNameRule rule = new TaxLotDraftRequiredNameRule("tax lot draft needs an entry");
        TaxLotDraft item = TaxLotDrafts.newTaxLotDraft("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
