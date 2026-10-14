package com.acme.finance.revrec.deferral.proposal;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DeferralLedgerCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        DeferralLedgerCodeLengthRule rule = new DeferralLedgerCodeLengthRule(16);
        DeferralLedger item = DeferralLedgers.newDeferralLedger("x", "y");
        item.setCode("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
