package com.acme.finance.revrec.contract.batch;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LenientContractTargetLocaleLengthRuleTest {
    @Test
    void flagsALongLocale() {
        LenientContractTargetLocaleLengthRule rule = new LenientContractTargetLocaleLengthRule(64);
        LenientContractTarget item = LenientContractTargets.newLenientContractTarget("x", "y");
        item.setLocale("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLocale("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
