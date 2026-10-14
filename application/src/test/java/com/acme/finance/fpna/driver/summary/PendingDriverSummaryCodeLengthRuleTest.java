package com.acme.finance.fpna.driver.summary;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PendingDriverSummaryCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        PendingDriverSummaryCodeLengthRule rule = new PendingDriverSummaryCodeLengthRule(3600);
        PendingDriverSummary item = PendingDriverSummaries.newPendingDriverSummary("x", "y");
        item.setCode("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
