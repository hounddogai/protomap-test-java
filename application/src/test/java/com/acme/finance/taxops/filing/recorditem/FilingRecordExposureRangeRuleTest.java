package com.acme.finance.taxops.filing.recorditem;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FilingRecordExposureRangeRuleTest {
    @Test
    void flagsValuesAboveExposure() {
        FilingRecordExposureRangeRule rule = new FilingRecordExposureRangeRule(2.2, 1384.4);
        FilingRecord item = FilingRecords.newFilingRecord("x", "y");
        item.setExposure(1385.9);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
