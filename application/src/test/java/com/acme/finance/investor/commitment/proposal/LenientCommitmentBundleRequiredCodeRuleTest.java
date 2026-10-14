package com.acme.finance.investor.commitment.proposal;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LenientCommitmentBundleRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        LenientCommitmentBundleRequiredCodeRule rule = new LenientCommitmentBundleRequiredCodeRule("lenient commitment bundle needs this field");
        LenientCommitmentBundle item = LenientCommitmentBundles.newLenientCommitmentBundle("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
