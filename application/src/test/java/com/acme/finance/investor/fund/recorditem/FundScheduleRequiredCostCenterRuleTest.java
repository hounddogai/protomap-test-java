package com.acme.finance.investor.fund.recorditem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FundScheduleRequiredCostCenterRuleTest {
    @Test
    void flagsABlankCostCenter() {
        FundScheduleRequiredCostCenterRule rule = new FundScheduleRequiredCostCenterRule("fund schedule needs an entry");
        FundSchedule item = FundSchedules.newFundSchedule("", "");
        item.setCostCenter("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
