package com.acme.finance.spendctl.vendorspend.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class VendorSpendReservationRequiredGlAccountRuleTest {
    @Test
    void flagsABlankGlAccount() {
        VendorSpendReservationRequiredGlAccountRule rule = new VendorSpendReservationRequiredGlAccountRule("vendor spend reservation needs an entry");
        VendorSpendReservation item = VendorSpendReservations.newVendorSpendReservation("", "");
        item.setGlAccount("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
