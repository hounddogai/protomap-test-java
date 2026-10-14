package com.acme.finance.fpna.driver.summary;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PendingDriverSummaryRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        PendingDriverSummaryRequiredNameRule rule = new PendingDriverSummaryRequiredNameRule("pending driver summary needs this field");
        PendingDriverSummary item = PendingDriverSummaries.newPendingDriverSummary("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
