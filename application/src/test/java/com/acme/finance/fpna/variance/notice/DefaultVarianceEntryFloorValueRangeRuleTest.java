package com.acme.finance.fpna.variance.notice;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DefaultVarianceEntryFloorValueRangeRuleTest {
    @Test
    void flagsValuesAboveFloorValue() {
        DefaultVarianceEntryFloorValueRangeRule rule = new DefaultVarianceEntryFloorValueRangeRule(4.8, 2323.7);
        DefaultVarianceEntry item = DefaultVarianceEntries.newDefaultVarianceEntry("x", "y");
        item.setFloorValue(2325.2);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
