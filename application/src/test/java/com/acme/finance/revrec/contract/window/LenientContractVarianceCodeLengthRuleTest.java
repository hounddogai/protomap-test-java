package com.acme.finance.revrec.contract.window;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LenientContractVarianceCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        LenientContractVarianceCodeLengthRule rule = new LenientContractVarianceCodeLengthRule(86400);
        LenientContractVariance item = LenientContractVariances.newLenientContractVariance("x", "y");
        item.setCode("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
