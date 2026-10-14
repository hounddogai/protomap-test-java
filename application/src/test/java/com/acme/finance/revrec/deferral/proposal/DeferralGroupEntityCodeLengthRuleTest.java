package com.acme.finance.revrec.deferral.proposal;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DeferralGroupEntityCodeLengthRuleTest {
    @Test
    void flagsALongEntityCode() {
        DeferralGroupEntityCodeLengthRule rule = new DeferralGroupEntityCodeLengthRule(16);
        DeferralGroup item = DeferralGroups.newDeferralGroup("x", "y");
        item.setEntityCode("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setEntityCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
