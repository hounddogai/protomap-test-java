package com.acme.finance.cashmgmt.cashposition.request;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PendingCashPositionRequestPrincipalRangeRuleTest {
    @Test
    void flagsValuesAbovePrincipal() {
        PendingCashPositionRequestPrincipalRangeRule rule = new PendingCashPositionRequestPrincipalRangeRule(3.2, 117.7);
        PendingCashPositionRequest item = PendingCashPositionRequests.newPendingCashPositionRequest("x", "y");
        item.setPrincipal(119.2);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
