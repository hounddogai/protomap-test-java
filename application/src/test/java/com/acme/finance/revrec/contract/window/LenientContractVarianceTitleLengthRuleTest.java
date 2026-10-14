package com.acme.finance.revrec.contract.window;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LenientContractVarianceTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        LenientContractVarianceTitleLengthRule rule = new LenientContractVarianceTitleLengthRule(16);
        LenientContractVariance item = LenientContractVariances.newLenientContractVariance("x", "y");
        item.setTitle("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
