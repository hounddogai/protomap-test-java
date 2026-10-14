package com.acme.finance.regreport.statutoryreturn.entry;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StatutoryReturnClaimLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        StatutoryReturnClaimLabelLengthRule rule = new StatutoryReturnClaimLabelLengthRule(32);
        StatutoryReturnClaim item = StatutoryReturnClaims.newStatutoryReturnClaim("x", "y");
        item.setLabel("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
