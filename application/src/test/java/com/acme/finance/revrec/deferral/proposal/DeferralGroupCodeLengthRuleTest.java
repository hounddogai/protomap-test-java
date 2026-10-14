package com.acme.finance.revrec.deferral.proposal;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DeferralGroupCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        DeferralGroupCodeLengthRule rule = new DeferralGroupCodeLengthRule(86400);
        DeferralGroup item = DeferralGroups.newDeferralGroup("x", "y");
        item.setCode("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
