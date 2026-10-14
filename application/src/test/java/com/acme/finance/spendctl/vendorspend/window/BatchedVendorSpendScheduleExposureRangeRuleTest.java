package com.acme.finance.spendctl.vendorspend.window;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BatchedVendorSpendScheduleExposureRangeRuleTest {
    @Test
    void flagsValuesAboveExposure() {
        BatchedVendorSpendScheduleExposureRangeRule rule = new BatchedVendorSpendScheduleExposureRangeRule(8.2, 4433.7);
        BatchedVendorSpendSchedule item = BatchedVendorSpendSchedules.newBatchedVendorSpendSchedule("x", "y");
        item.setExposure(4435.2);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
