package com.acme.finance.spendctl.vendorspend.window;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BatchedVendorSpendScheduleRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        BatchedVendorSpendScheduleRequiredNameRule rule = new BatchedVendorSpendScheduleRequiredNameRule("batched vendor spend schedule needs this field");
        BatchedVendorSpendSchedule item = BatchedVendorSpendSchedules.newBatchedVendorSpendSchedule("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
