package com.acme.finance.spendctl.vendorspend.review;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RegionalVendorSpendLedgerRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        RegionalVendorSpendLedgerRequiredNameRule rule = new RegionalVendorSpendLedgerRequiredNameRule("regional vendor spend ledger needs this field");
        RegionalVendorSpendLedger item = RegionalVendorSpendLedgers.newRegionalVendorSpendLedger("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
