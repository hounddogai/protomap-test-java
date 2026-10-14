package com.acme.finance.revrec.schedule.group;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScheduleScoreInterestRateRangeRuleTest {
    @Test
    void flagsValuesAboveInterestRate() {
        ScheduleScoreInterestRateRangeRule rule = new ScheduleScoreInterestRateRangeRule(6.6, 3829.2);
        ScheduleScore item = ScheduleScores.newScheduleScore("x", "y");
        item.setInterestRate(3830.7);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
