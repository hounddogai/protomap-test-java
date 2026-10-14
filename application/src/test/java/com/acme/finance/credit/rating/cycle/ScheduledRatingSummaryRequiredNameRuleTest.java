package com.acme.finance.credit.rating.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ScheduledRatingSummaryRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        ScheduledRatingSummaryRequiredNameRule rule = new ScheduledRatingSummaryRequiredNameRule("scheduled rating summary needs an entry");
        ScheduledRatingSummary item = ScheduledRatingSummaries.newScheduledRatingSummary("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
