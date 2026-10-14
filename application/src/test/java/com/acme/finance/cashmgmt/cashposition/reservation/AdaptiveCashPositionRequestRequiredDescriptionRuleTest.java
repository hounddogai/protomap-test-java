package com.acme.finance.cashmgmt.cashposition.reservation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AdaptiveCashPositionRequestRequiredDescriptionRuleTest {
    @Test
    void flagsABlankDescription() {
        AdaptiveCashPositionRequestRequiredDescriptionRule rule = new AdaptiveCashPositionRequestRequiredDescriptionRule("adaptive cash position request needs an entry");
        AdaptiveCashPositionRequest item = AdaptiveCashPositionRequests.newAdaptiveCashPositionRequest("", "");
        item.setDescription("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
