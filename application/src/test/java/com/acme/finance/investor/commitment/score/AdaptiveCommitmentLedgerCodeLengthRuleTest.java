package com.acme.finance.investor.commitment.score;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AdaptiveCommitmentLedgerCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        AdaptiveCommitmentLedgerCodeLengthRule rule = new AdaptiveCommitmentLedgerCodeLengthRule(16);
        AdaptiveCommitmentLedger item = AdaptiveCommitmentLedgers.newAdaptiveCommitmentLedger("x", "y");
        item.setCode("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
