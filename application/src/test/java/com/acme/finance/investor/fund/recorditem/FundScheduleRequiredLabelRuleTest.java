package com.acme.finance.investor.fund.recorditem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FundScheduleRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        FundScheduleRequiredLabelRule rule = new FundScheduleRequiredLabelRule("fund schedule needs this field");
        FundSchedule item = FundSchedules.newFundSchedule("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
