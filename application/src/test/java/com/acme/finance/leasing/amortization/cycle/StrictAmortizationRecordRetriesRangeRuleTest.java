package com.acme.finance.leasing.amortization.cycle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StrictAmortizationRecordRetriesRangeRuleTest {
    @Test
    void flagsValuesAboveRetries() {
        StrictAmortizationRecordRetriesRangeRule rule = new StrictAmortizationRecordRetriesRangeRule(120, 1000);
        StrictAmortizationRecord item = StrictAmortizationRecords.newStrictAmortizationRecord("x", "y");
        item.setRetries(1001);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
