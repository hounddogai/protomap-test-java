package com.acme.finance.fpna.planversion.baseline;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ScheduledPlanVersionRequestLedgerCodeLengthRuleTest {
    @Test
    void flagsALongLedgerCode() {
        ScheduledPlanVersionRequestLedgerCodeLengthRule rule = new ScheduledPlanVersionRequestLedgerCodeLengthRule(1000);
        ScheduledPlanVersionRequest item = ScheduledPlanVersionRequests.newScheduledPlanVersionRequest("x", "y");
        item.setLedgerCode("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLedgerCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
