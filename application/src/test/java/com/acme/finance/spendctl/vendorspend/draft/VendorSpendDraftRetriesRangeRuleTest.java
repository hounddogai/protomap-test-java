package com.acme.finance.spendctl.vendorspend.draft;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class VendorSpendDraftRetriesRangeRuleTest {
    @Test
    void flagsValuesAboveRetries() {
        VendorSpendDraftRetriesRangeRule rule = new VendorSpendDraftRetriesRangeRule(64, 1000);
        VendorSpendDraft item = VendorSpendDrafts.newVendorSpendDraft("x", "y");
        item.setRetries(1001);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
