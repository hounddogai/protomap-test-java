package com.acme.finance.revrec.contract.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LenientContractBundleRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        LenientContractBundleRequiredCodeRule rule = new LenientContractBundleRequiredCodeRule("lenient contract bundle needs a value");
        LenientContractBundle item = LenientContractBundles.newLenientContractBundle("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
