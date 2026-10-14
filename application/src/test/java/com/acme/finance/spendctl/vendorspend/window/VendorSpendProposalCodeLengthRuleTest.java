package com.acme.finance.spendctl.vendorspend.window;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class VendorSpendProposalCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        VendorSpendProposalCodeLengthRule rule = new VendorSpendProposalCodeLengthRule(32);
        VendorSpendProposal item = VendorSpendProposals.newVendorSpendProposal("x", "y");
        item.setCode("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
