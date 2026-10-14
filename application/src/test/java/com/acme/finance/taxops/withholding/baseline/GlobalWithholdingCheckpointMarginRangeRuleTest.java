package com.acme.finance.taxops.withholding.baseline;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class GlobalWithholdingCheckpointMarginRangeRuleTest {
    @Test
    void flagsValuesAboveMargin() {
        GlobalWithholdingCheckpointMarginRangeRule rule = new GlobalWithholdingCheckpointMarginRangeRule(4.9, 2087.1);
        GlobalWithholdingCheckpoint item = GlobalWithholdingCheckpoints.newGlobalWithholdingCheckpoint("x", "y");
        item.setMargin(2088.6);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
