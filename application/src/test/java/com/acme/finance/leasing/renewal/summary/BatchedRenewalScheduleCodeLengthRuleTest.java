package com.acme.finance.leasing.renewal.summary;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BatchedRenewalScheduleCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        BatchedRenewalScheduleCodeLengthRule rule = new BatchedRenewalScheduleCodeLengthRule(120);
        BatchedRenewalSchedule item = BatchedRenewalSchedules.newBatchedRenewalSchedule("x", "y");
        item.setCode("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
