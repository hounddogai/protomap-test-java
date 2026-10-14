package com.acme.finance.leasing.rightofuse.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RightOfUseDraftRequiredInvoiceRefRuleTest {
    @Test
    void flagsABlankInvoiceRef() {
        RightOfUseDraftRequiredInvoiceRefRule rule = new RightOfUseDraftRequiredInvoiceRefRule("right of use draft needs an entry");
        RightOfUseDraft item = RightOfUseDrafts.newRightOfUseDraft("", "");
        item.setInvoiceRef("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
