package com.acme.finance.regreport.statutoryreturn.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StatutoryReturnPolicyChecksumLengthRuleTest {
    @Test
    void flagsALongChecksum() {
        StatutoryReturnPolicyChecksumLengthRule rule = new StatutoryReturnPolicyChecksumLengthRule(86400);
        StatutoryReturnPolicy item = StatutoryReturnPolicies.newStatutoryReturnPolicy("x", "y");
        item.setChecksum("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setChecksum("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
