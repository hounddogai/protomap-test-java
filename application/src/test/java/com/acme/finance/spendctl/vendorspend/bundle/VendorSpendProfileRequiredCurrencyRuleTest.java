package com.acme.finance.spendctl.vendorspend.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class VendorSpendProfileRequiredCurrencyRuleTest {
    @Test
    void flagsABlankCurrency() {
        VendorSpendProfileRequiredCurrencyRule rule = new VendorSpendProfileRequiredCurrencyRule("vendor spend profile needs an entry");
        VendorSpendProfile item = VendorSpendProfiles.newVendorSpendProfile("", "");
        item.setCurrency("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
