package com.acme.finance.leasing.renewal.window;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RenewalProposalDiscountRangeRuleTest {
    @Test
    void flagsValuesAboveDiscount() {
        RenewalProposalDiscountRangeRule rule = new RenewalProposalDiscountRangeRule(2.3, 3834.0);
        RenewalProposal item = RenewalProposals.newRenewalProposal("x", "y");
        item.setDiscount(3835.5);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
