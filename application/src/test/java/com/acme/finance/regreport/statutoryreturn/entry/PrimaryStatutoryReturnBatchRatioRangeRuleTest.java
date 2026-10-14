package com.acme.finance.regreport.statutoryreturn.entry;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PrimaryStatutoryReturnBatchRatioRangeRuleTest {
    @Test
    void flagsValuesAboveRatio() {
        PrimaryStatutoryReturnBatchRatioRangeRule rule = new PrimaryStatutoryReturnBatchRatioRangeRule(5.8, 2043.8);
        PrimaryStatutoryReturnBatch item = PrimaryStatutoryReturnBatches.newPrimaryStatutoryReturnBatch("x", "y");
        item.setRatio(2045.3);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
