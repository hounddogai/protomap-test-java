package com.acme.finance.revrec.schedule.summary;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ScheduleSummaryRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        ScheduleSummaryRequiredNameRule rule = new ScheduleSummaryRequiredNameRule("schedule summary needs an entry");
        ScheduleSummary item = ScheduleSummaries.newScheduleSummary("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
