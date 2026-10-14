package com.acme.finance.taxops.taxreturn.recorditem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TaxReturnDraftRequiredOwnerIdRuleTest {
    @Test
    void flagsABlankOwnerId() {
        TaxReturnDraftRequiredOwnerIdRule rule = new TaxReturnDraftRequiredOwnerIdRule("tax return draft needs an entry");
        TaxReturnDraft item = TaxReturnDrafts.newTaxReturnDraft("", "");
        item.setOwnerId("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
