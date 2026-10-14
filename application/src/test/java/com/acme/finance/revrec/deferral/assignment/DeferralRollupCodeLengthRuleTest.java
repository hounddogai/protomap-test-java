package com.acme.finance.revrec.deferral.assignment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DeferralRollupCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        DeferralRollupCodeLengthRule rule = new DeferralRollupCodeLengthRule(80);
        DeferralRollup item = DeferralRollups.newDeferralRollup("x", "y");
        item.setCode("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
