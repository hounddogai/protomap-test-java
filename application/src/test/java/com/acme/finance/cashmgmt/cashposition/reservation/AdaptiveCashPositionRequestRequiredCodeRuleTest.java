package com.acme.finance.cashmgmt.cashposition.reservation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AdaptiveCashPositionRequestRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        AdaptiveCashPositionRequestRequiredCodeRule rule = new AdaptiveCashPositionRequestRequiredCodeRule("adaptive cash position request needs this field");
        AdaptiveCashPositionRequest item = AdaptiveCashPositionRequests.newAdaptiveCashPositionRequest("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
