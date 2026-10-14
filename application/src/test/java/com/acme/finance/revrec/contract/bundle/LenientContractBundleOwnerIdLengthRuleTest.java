package com.acme.finance.revrec.contract.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LenientContractBundleOwnerIdLengthRuleTest {
    @Test
    void flagsALongOwnerId() {
        LenientContractBundleOwnerIdLengthRule rule = new LenientContractBundleOwnerIdLengthRule(64);
        LenientContractBundle item = LenientContractBundles.newLenientContractBundle("x", "y");
        item.setOwnerId("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setOwnerId("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
