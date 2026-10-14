package com.acme.finance.revrec.contract.bundle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LenientContractBundleMarginRangeRuleTest {
    @Test
    void flagsValuesAboveMargin() {
        LenientContractBundleMarginRangeRule rule = new LenientContractBundleMarginRangeRule(2.9, 1245.2);
        LenientContractBundle item = LenientContractBundles.newLenientContractBundle("x", "y");
        item.setMargin(1246.7);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
