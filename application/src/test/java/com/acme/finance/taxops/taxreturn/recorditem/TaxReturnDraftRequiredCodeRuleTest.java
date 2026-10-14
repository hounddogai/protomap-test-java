package com.acme.finance.taxops.taxreturn.recorditem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TaxReturnDraftRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        TaxReturnDraftRequiredCodeRule rule = new TaxReturnDraftRequiredCodeRule("tax return draft needs a value");
        TaxReturnDraft item = TaxReturnDrafts.newTaxReturnDraft("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
