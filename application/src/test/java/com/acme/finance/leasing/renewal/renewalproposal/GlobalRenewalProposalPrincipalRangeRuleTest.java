package com.acme.finance.leasing.renewal.renewalproposal;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class GlobalRenewalProposalPrincipalRangeRuleTest {
    @Test
    void flagsValuesAbovePrincipal() {
        GlobalRenewalProposalPrincipalRangeRule rule = new GlobalRenewalProposalPrincipalRangeRule(3.7, 2808.3);
        GlobalRenewalProposal item = GlobalRenewalProposals.newGlobalRenewalProposal("x", "y");
        item.setPrincipal(2809.8);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
