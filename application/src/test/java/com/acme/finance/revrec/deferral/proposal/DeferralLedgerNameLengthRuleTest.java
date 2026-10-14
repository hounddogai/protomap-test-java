package com.acme.finance.revrec.deferral.proposal;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DeferralLedgerNameLengthRuleTest {
    @Test
    void flagsALongName() {
        DeferralLedgerNameLengthRule rule = new DeferralLedgerNameLengthRule(16);
        DeferralLedger item = DeferralLedgers.newDeferralLedger("x", "y");
        item.setName("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
