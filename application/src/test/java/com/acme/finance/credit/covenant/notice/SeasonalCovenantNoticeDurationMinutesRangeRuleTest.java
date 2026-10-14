package com.acme.finance.credit.covenant.notice;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SeasonalCovenantNoticeDurationMinutesRangeRuleTest {
    @Test
    void flagsValuesAboveDurationMinutes() {
        SeasonalCovenantNoticeDurationMinutesRangeRule rule = new SeasonalCovenantNoticeDurationMinutesRangeRule(3600, 86400);
        SeasonalCovenantNotice item = SeasonalCovenantNotices.newSeasonalCovenantNotice("x", "y");
        item.setDurationMinutes(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
