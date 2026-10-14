package com.acme.finance.spendctl.vendorspend.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class VendorSpendDraftTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        VendorSpendDraftTitleLengthRule rule = new VendorSpendDraftTitleLengthRule(86400);
        VendorSpendDraft item = VendorSpendDrafts.newVendorSpendDraft("x", "y");
        item.setTitle("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
