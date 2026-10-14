package com.acme.finance.taxops.withholding.checkpoint;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class WithholdingScheduleRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        WithholdingScheduleRequiredCodeRule rule = new WithholdingScheduleRequiredCodeRule("withholding schedule needs an entry");
        WithholdingSchedule item = WithholdingSchedules.newWithholdingSchedule("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
