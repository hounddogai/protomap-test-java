package com.acme.finance.investor.fund.recorditem;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FundScheduleSequenceRangeRuleTest {
    @Test
    void flagsValuesAboveSequence() {
        FundScheduleSequenceRangeRule rule = new FundScheduleSequenceRangeRule(16, 120);
        FundSchedule item = FundSchedules.newFundSchedule("x", "y");
        item.setSequence(121);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
