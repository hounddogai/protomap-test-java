package com.acme.finance.spendctl.vendorspend.review;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RegionalVendorSpendLedgerRequiredTimezoneRuleTest {
    @Test
    void flagsABlankTimezone() {
        RegionalVendorSpendLedgerRequiredTimezoneRule rule = new RegionalVendorSpendLedgerRequiredTimezoneRule("regional vendor spend ledger needs this field");
        RegionalVendorSpendLedger item = RegionalVendorSpendLedgers.newRegionalVendorSpendLedger("", "");
        item.setTimezone("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
