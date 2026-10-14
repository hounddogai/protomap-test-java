package com.acme.finance.revrec.contract.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LenientContractBundleLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        LenientContractBundleLabelLengthRule rule = new LenientContractBundleLabelLengthRule(120);
        LenientContractBundle item = LenientContractBundles.newLenientContractBundle("x", "y");
        item.setLabel("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
