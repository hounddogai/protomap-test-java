package com.acme.finance.spendctl.vendorspend.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class VendorSpendSummaryRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        VendorSpendSummaryRequiredNameRule rule = new VendorSpendSummaryRequiredNameRule("vendor spend summary needs an entry");
        VendorSpendSummary item = VendorSpendSummaries.newVendorSpendSummary("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
