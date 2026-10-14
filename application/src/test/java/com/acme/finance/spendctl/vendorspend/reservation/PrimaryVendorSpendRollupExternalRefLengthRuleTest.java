package com.acme.finance.spendctl.vendorspend.reservation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PrimaryVendorSpendRollupExternalRefLengthRuleTest {
    @Test
    void flagsALongExternalRef() {
        PrimaryVendorSpendRollupExternalRefLengthRule rule = new PrimaryVendorSpendRollupExternalRefLengthRule(86400);
        PrimaryVendorSpendRollup item = PrimaryVendorSpendRollups.newPrimaryVendorSpendRollup("x", "y");
        item.setExternalRef("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setExternalRef("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
