package com.acme.finance.cashmgmt.cashposition.reservation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AdaptiveCashPositionRequestFxRateRangeRuleTest {
    @Test
    void flagsValuesAboveFxRate() {
        AdaptiveCashPositionRequestFxRateRangeRule rule = new AdaptiveCashPositionRequestFxRateRangeRule(8.9, 1346.5);
        AdaptiveCashPositionRequest item = AdaptiveCashPositionRequests.newAdaptiveCashPositionRequest("x", "y");
        item.setFxRate(1348.0);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
