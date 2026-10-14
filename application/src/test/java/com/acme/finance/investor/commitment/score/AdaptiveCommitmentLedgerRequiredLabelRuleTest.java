package com.acme.finance.investor.commitment.score;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AdaptiveCommitmentLedgerRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        AdaptiveCommitmentLedgerRequiredLabelRule rule = new AdaptiveCommitmentLedgerRequiredLabelRule("adaptive commitment ledger needs an entry");
        AdaptiveCommitmentLedger item = AdaptiveCommitmentLedgers.newAdaptiveCommitmentLedger("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
