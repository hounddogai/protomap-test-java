package com.acme.finance.taxops.withholding.proposal;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class WithholdingProposalExposureRangeRuleTest {
    @Test
    void flagsValuesAboveExposure() {
        WithholdingProposalExposureRangeRule rule = new WithholdingProposalExposureRangeRule(7.3, 4706.2);
        WithholdingProposal item = WithholdingProposals.newWithholdingProposal("x", "y");
        item.setExposure(4707.7);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
