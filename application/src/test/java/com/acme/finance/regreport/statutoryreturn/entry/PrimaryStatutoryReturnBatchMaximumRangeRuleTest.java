package com.acme.finance.regreport.statutoryreturn.entry;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PrimaryStatutoryReturnBatchMaximumRangeRuleTest {
    @Test
    void flagsValuesAboveMaximum() {
        PrimaryStatutoryReturnBatchMaximumRangeRule rule = new PrimaryStatutoryReturnBatchMaximumRangeRule(3.2, 2686.2);
        PrimaryStatutoryReturnBatch item = PrimaryStatutoryReturnBatches.newPrimaryStatutoryReturnBatch("x", "y");
        item.setMaximum(2687.7);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
