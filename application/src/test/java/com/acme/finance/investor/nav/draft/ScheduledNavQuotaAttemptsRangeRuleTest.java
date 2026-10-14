package com.acme.finance.investor.nav.draft;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScheduledNavQuotaAttemptsRangeRuleTest {
    @Test
    void flagsValuesAboveAttempts() {
        ScheduledNavQuotaAttemptsRangeRule rule = new ScheduledNavQuotaAttemptsRangeRule(16, 80);
        ScheduledNavQuota item = ScheduledNavQuotas.newScheduledNavQuota("x", "y");
        item.setAttempts(81);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
