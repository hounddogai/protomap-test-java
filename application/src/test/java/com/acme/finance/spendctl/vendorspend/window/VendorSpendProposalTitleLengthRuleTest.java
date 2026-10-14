package com.acme.finance.spendctl.vendorspend.window;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class VendorSpendProposalTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        VendorSpendProposalTitleLengthRule rule = new VendorSpendProposalTitleLengthRule(3600);
        VendorSpendProposal item = VendorSpendProposals.newVendorSpendProposal("x", "y");
        item.setTitle("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
