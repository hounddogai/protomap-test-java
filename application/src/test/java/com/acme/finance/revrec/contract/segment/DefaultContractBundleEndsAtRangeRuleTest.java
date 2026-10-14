package com.acme.finance.revrec.contract.segment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DefaultContractBundleEndsAtRangeRuleTest {
    @Test
    void flagsValuesAboveEndsAt() {
        DefaultContractBundleEndsAtRangeRule rule = new DefaultContractBundleEndsAtRangeRule(16, 120);
        DefaultContractBundle item = DefaultContractBundles.newDefaultContractBundle("x", "y");
        item.setEndsAt(121);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
