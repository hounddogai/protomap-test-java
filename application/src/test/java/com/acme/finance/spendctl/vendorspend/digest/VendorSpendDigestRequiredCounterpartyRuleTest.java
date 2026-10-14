package com.acme.finance.spendctl.vendorspend.digest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class VendorSpendDigestRequiredCounterpartyRuleTest {
    @Test
    void flagsABlankCounterparty() {
        VendorSpendDigestRequiredCounterpartyRule rule = new VendorSpendDigestRequiredCounterpartyRule("vendor spend digest needs this field");
        VendorSpendDigest item = VendorSpendDigests.newVendorSpendDigest("", "");
        item.setCounterparty("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
