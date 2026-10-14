package com.acme.finance.revrec.deferral.proposal;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DeferralLedgerBatchSizeRangeRuleTest {
    @Test
    void flagsValuesAboveBatchSize() {
        DeferralLedgerBatchSizeRangeRule rule = new DeferralLedgerBatchSizeRangeRule(80, 255);
        DeferralLedger item = DeferralLedgers.newDeferralLedger("x", "y");
        item.setBatchSize(256);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
