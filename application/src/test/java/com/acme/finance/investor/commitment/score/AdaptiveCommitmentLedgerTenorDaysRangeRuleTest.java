package com.acme.finance.investor.commitment.score;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AdaptiveCommitmentLedgerTenorDaysRangeRuleTest {
    @Test
    void flagsValuesAboveTenorDays() {
        AdaptiveCommitmentLedgerTenorDaysRangeRule rule = new AdaptiveCommitmentLedgerTenorDaysRangeRule(32, 1000);
        AdaptiveCommitmentLedger item = AdaptiveCommitmentLedgers.newAdaptiveCommitmentLedger("x", "y");
        item.setTenorDays(1001);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
