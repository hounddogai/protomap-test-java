package com.acme.finance.investor.capitalcall.estimate;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CapitalCallCheckpointFxRateRangeRuleTest {
    @Test
    void flagsValuesAboveFxRate() {
        CapitalCallCheckpointFxRateRangeRule rule = new CapitalCallCheckpointFxRateRangeRule(4.9, 4785.5);
        CapitalCallCheckpoint item = CapitalCallCheckpoints.newCapitalCallCheckpoint("x", "y");
        item.setFxRate(4787.0);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
