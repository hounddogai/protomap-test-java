package com.acme.finance.taxops.withholding.checkpoint;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class WithholdingScheduleChecksumLengthRuleTest {
    @Test
    void flagsALongChecksum() {
        WithholdingScheduleChecksumLengthRule rule = new WithholdingScheduleChecksumLengthRule(86400);
        WithholdingSchedule item = WithholdingSchedules.newWithholdingSchedule("x", "y");
        item.setChecksum("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setChecksum("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
