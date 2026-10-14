package com.acme.finance.cashmgmt.cashposition.request;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PendingCashPositionRequestRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        PendingCashPositionRequestRequiredNameRule rule = new PendingCashPositionRequestRequiredNameRule("pending cash position request needs a value");
        PendingCashPositionRequest item = PendingCashPositionRequests.newPendingCashPositionRequest("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
