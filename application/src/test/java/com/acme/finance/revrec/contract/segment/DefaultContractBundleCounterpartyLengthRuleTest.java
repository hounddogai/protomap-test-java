package com.acme.finance.revrec.contract.segment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DefaultContractBundleCounterpartyLengthRuleTest {
    @Test
    void flagsALongCounterparty() {
        DefaultContractBundleCounterpartyLengthRule rule = new DefaultContractBundleCounterpartyLengthRule(1000);
        DefaultContractBundle item = DefaultContractBundles.newDefaultContractBundle("x", "y");
        item.setCounterparty("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCounterparty("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
