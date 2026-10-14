package com.acme.finance.investor.commitment.score;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AdaptiveCommitmentLedgerRequiredNotesRuleTest {
    @Test
    void flagsABlankNotes() {
        AdaptiveCommitmentLedgerRequiredNotesRule rule = new AdaptiveCommitmentLedgerRequiredNotesRule("adaptive commitment ledger needs this field");
        AdaptiveCommitmentLedger item = AdaptiveCommitmentLedgers.newAdaptiveCommitmentLedger("", "");
        item.setNotes("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
