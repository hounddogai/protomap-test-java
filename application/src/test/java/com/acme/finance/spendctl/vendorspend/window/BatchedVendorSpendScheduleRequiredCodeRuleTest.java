package com.acme.finance.spendctl.vendorspend.window;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BatchedVendorSpendScheduleRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        BatchedVendorSpendScheduleRequiredCodeRule rule = new BatchedVendorSpendScheduleRequiredCodeRule("batched vendor spend schedule needs this field");
        BatchedVendorSpendSchedule item = BatchedVendorSpendSchedules.newBatchedVendorSpendSchedule("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
