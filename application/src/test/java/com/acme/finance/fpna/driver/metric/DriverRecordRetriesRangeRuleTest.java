package com.acme.finance.fpna.driver.metric;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DriverRecordRetriesRangeRuleTest {
    @Test
    void flagsValuesAboveRetries() {
        DriverRecordRetriesRangeRule rule = new DriverRecordRetriesRangeRule(64, 255);
        DriverRecord item = DriverRecords.newDriverRecord("x", "y");
        item.setRetries(256);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
