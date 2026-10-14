package com.acme.finance.spendctl.vendorspend.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class VendorSpendDraftExternalRefLengthRuleTest {
    @Test
    void flagsALongExternalRef() {
        VendorSpendDraftExternalRefLengthRule rule = new VendorSpendDraftExternalRefLengthRule(86400);
        VendorSpendDraft item = VendorSpendDrafts.newVendorSpendDraft("x", "y");
        item.setExternalRef("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setExternalRef("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
