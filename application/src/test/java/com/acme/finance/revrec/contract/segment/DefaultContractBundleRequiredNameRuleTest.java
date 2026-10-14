package com.acme.finance.revrec.contract.segment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DefaultContractBundleRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        DefaultContractBundleRequiredNameRule rule = new DefaultContractBundleRequiredNameRule("default contract bundle needs a value");
        DefaultContractBundle item = DefaultContractBundles.newDefaultContractBundle("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
