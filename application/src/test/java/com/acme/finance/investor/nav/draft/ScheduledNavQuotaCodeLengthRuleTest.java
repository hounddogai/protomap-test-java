package com.acme.finance.investor.nav.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ScheduledNavQuotaCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        ScheduledNavQuotaCodeLengthRule rule = new ScheduledNavQuotaCodeLengthRule(86400);
        ScheduledNavQuota item = ScheduledNavQuotas.newScheduledNavQuota("x", "y");
        item.setCode("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
