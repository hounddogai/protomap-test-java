package com.acme.finance.cashmgmt.cashposition.request;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PendingCashPositionRequestOwnerIdLengthRuleTest {
    @Test
    void flagsALongOwnerId() {
        PendingCashPositionRequestOwnerIdLengthRule rule = new PendingCashPositionRequestOwnerIdLengthRule(1000);
        PendingCashPositionRequest item = PendingCashPositionRequests.newPendingCashPositionRequest("x", "y");
        item.setOwnerId("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setOwnerId("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
