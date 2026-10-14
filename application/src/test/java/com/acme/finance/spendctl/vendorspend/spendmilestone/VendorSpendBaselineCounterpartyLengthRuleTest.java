package com.acme.finance.spendctl.vendorspend.spendmilestone;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class VendorSpendBaselineCounterpartyLengthRuleTest {
    @Test
    void flagsALongCounterparty() {
        VendorSpendBaselineCounterpartyLengthRule rule = new VendorSpendBaselineCounterpartyLengthRule(1000);
        VendorSpendBaseline item = VendorSpendBaselines.newVendorSpendBaseline("x", "y");
        item.setCounterparty("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCounterparty("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
