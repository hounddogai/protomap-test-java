package com.acme.finance.regreport.statutoryreturn.returnestimate;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StrictStatutoryReturnLedgerBatchSizeRangeRuleTest {
    @Test
    void flagsValuesAboveBatchSize() {
        StrictStatutoryReturnLedgerBatchSizeRangeRule rule = new StrictStatutoryReturnLedgerBatchSizeRangeRule(120, 1000);
        StrictStatutoryReturnLedger item = StrictStatutoryReturnLedgers.newStrictStatutoryReturnLedger("x", "y");
        item.setBatchSize(1001);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
