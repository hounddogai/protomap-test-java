package com.acme.finance.regreport.statutoryreturn.entry;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PrimaryStatutoryReturnBatchMarginRangeRuleTest {
    @Test
    void flagsValuesAboveMargin() {
        PrimaryStatutoryReturnBatchMarginRangeRule rule = new PrimaryStatutoryReturnBatchMarginRangeRule(7.4, 1657.4);
        PrimaryStatutoryReturnBatch item = PrimaryStatutoryReturnBatches.newPrimaryStatutoryReturnBatch("x", "y");
        item.setMargin(1658.9);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
