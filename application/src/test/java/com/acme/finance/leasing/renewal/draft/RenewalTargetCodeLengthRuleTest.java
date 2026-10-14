package com.acme.finance.leasing.renewal.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RenewalTargetCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        RenewalTargetCodeLengthRule rule = new RenewalTargetCodeLengthRule(120);
        RenewalTarget item = RenewalTargets.newRenewalTarget("x", "y");
        item.setCode("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
