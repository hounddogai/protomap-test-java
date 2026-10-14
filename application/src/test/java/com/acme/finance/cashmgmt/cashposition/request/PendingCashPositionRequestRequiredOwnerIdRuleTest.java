package com.acme.finance.cashmgmt.cashposition.request;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PendingCashPositionRequestRequiredOwnerIdRuleTest {
    @Test
    void flagsABlankOwnerId() {
        PendingCashPositionRequestRequiredOwnerIdRule rule = new PendingCashPositionRequestRequiredOwnerIdRule("pending cash position request needs this field");
        PendingCashPositionRequest item = PendingCashPositionRequests.newPendingCashPositionRequest("", "");
        item.setOwnerId("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
