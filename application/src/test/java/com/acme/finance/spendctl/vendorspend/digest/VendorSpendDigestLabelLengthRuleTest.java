package com.acme.finance.spendctl.vendorspend.digest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class VendorSpendDigestLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        VendorSpendDigestLabelLengthRule rule = new VendorSpendDigestLabelLengthRule(3600);
        VendorSpendDigest item = VendorSpendDigests.newVendorSpendDigest("x", "y");
        item.setLabel("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
