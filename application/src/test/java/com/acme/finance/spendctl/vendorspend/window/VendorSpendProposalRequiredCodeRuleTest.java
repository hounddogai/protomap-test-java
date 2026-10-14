package com.acme.finance.spendctl.vendorspend.window;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class VendorSpendProposalRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        VendorSpendProposalRequiredCodeRule rule = new VendorSpendProposalRequiredCodeRule("vendor spend proposal needs this field");
        VendorSpendProposal item = VendorSpendProposals.newVendorSpendProposal("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
