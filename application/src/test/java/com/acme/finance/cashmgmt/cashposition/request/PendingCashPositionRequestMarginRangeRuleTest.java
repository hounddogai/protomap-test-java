package com.acme.finance.cashmgmt.cashposition.request;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PendingCashPositionRequestMarginRangeRuleTest {
    @Test
    void flagsValuesAboveMargin() {
        PendingCashPositionRequestMarginRangeRule rule = new PendingCashPositionRequestMarginRangeRule(6.2, 2491.2);
        PendingCashPositionRequest item = PendingCashPositionRequests.newPendingCashPositionRequest("x", "y");
        item.setMargin(2492.7);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
