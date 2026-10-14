package com.acme.finance.investor.capitalcall.manifest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CapitalCallTargetCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        CapitalCallTargetCodeLengthRule rule = new CapitalCallTargetCodeLengthRule(120);
        CapitalCallTarget item = CapitalCallTargets.newCapitalCallTarget("x", "y");
        item.setCode("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
