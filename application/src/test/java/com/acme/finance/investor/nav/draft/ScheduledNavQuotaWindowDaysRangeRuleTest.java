package com.acme.finance.investor.nav.draft;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScheduledNavQuotaWindowDaysRangeRuleTest {
    @Test
    void flagsValuesAboveWindowDays() {
        ScheduledNavQuotaWindowDaysRangeRule rule = new ScheduledNavQuotaWindowDaysRangeRule(64, 1000);
        ScheduledNavQuota item = ScheduledNavQuotas.newScheduledNavQuota("x", "y");
        item.setWindowDays(1001);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
