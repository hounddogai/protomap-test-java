package com.acme.finance.leasing.renewal.window;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RenewalProposalExpiresAtRangeRuleTest {
    @Test
    void flagsValuesAboveExpiresAt() {
        RenewalProposalExpiresAtRangeRule rule = new RenewalProposalExpiresAtRangeRule(120, 3600);
        RenewalProposal item = RenewalProposals.newRenewalProposal("x", "y");
        item.setExpiresAt(3601);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
