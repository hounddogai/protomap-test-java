package com.acme.finance.revrec.contract.segment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DefaultContractBundleRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        DefaultContractBundleRequiredCodeRule rule = new DefaultContractBundleRequiredCodeRule("default contract bundle needs an entry");
        DefaultContractBundle item = DefaultContractBundles.newDefaultContractBundle("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
