package com.acme.finance.taxops.withholding.checkpoint;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class WithholdingScheduleRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        WithholdingScheduleRequiredLabelRule rule = new WithholdingScheduleRequiredLabelRule("withholding schedule needs this field");
        WithholdingSchedule item = WithholdingSchedules.newWithholdingSchedule("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
