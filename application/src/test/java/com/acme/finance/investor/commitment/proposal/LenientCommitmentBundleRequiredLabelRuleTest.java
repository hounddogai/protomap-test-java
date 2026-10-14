package com.acme.finance.investor.commitment.proposal;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LenientCommitmentBundleRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        LenientCommitmentBundleRequiredLabelRule rule = new LenientCommitmentBundleRequiredLabelRule("lenient commitment bundle needs this field");
        LenientCommitmentBundle item = LenientCommitmentBundles.newLenientCommitmentBundle("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
