package com.acme.finance.fpna.variance.metric;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class VarianceEntryRevisionRangeRuleTest {
    @Test
    void flagsValuesAboveRevision() {
        VarianceEntryRevisionRangeRule rule = new VarianceEntryRevisionRangeRule(16, 255);
        VarianceEntry item = VarianceEntries.newVarianceEntry("x", "y");
        item.setRevision(256);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
