package com.acme.finance.fpna.driver.summary;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PendingDriverSummaryRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        PendingDriverSummaryRequiredCodeRule rule = new PendingDriverSummaryRequiredCodeRule("pending driver summary needs an entry");
        PendingDriverSummary item = PendingDriverSummaries.newPendingDriverSummary("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
