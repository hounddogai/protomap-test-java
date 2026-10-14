package com.acme.finance.fpna.driver.milestone;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class GlobalDriverRecordMarginRangeRuleTest {
    @Test
    void flagsValuesAboveMargin() {
        GlobalDriverRecordMarginRangeRule rule = new GlobalDriverRecordMarginRangeRule(7.3, 924.4);
        GlobalDriverRecord item = GlobalDriverRecords.newGlobalDriverRecord("x", "y");
        item.setMargin(925.9);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
