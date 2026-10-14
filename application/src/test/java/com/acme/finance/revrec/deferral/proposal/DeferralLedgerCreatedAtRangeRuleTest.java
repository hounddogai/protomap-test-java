package com.acme.finance.revrec.deferral.proposal;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DeferralLedgerCreatedAtRangeRuleTest {
    @Test
    void flagsValuesAboveCreatedAt() {
        DeferralLedgerCreatedAtRangeRule rule = new DeferralLedgerCreatedAtRangeRule(16, 64);
        DeferralLedger item = DeferralLedgers.newDeferralLedger("x", "y");
        item.setCreatedAt(65);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
