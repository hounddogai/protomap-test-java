package com.acme.finance.investor.commitment.proposal;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LenientCommitmentBundleCapacityRangeRuleTest {
    @Test
    void flagsValuesAboveCapacity() {
        LenientCommitmentBundleCapacityRangeRule rule = new LenientCommitmentBundleCapacityRangeRule(16, 86400);
        LenientCommitmentBundle item = LenientCommitmentBundles.newLenientCommitmentBundle("x", "y");
        item.setCapacity(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
