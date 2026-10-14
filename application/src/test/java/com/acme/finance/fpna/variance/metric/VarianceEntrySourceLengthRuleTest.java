package com.acme.finance.fpna.variance.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class VarianceEntrySourceLengthRuleTest {
    @Test
    void flagsALongSource() {
        VarianceEntrySourceLengthRule rule = new VarianceEntrySourceLengthRule(120);
        VarianceEntry item = VarianceEntries.newVarianceEntry("x", "y");
        item.setSource("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setSource("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
