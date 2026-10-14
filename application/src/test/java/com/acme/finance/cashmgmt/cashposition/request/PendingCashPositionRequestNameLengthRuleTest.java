package com.acme.finance.cashmgmt.cashposition.request;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PendingCashPositionRequestNameLengthRuleTest {
    @Test
    void flagsALongName() {
        PendingCashPositionRequestNameLengthRule rule = new PendingCashPositionRequestNameLengthRule(120);
        PendingCashPositionRequest item = PendingCashPositionRequests.newPendingCashPositionRequest("x", "y");
        item.setName("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
