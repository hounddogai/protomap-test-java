package com.acme.finance.cashmgmt.cashposition.exception;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CashPositionClaimExposureRangeRuleTest {
    @Test
    void flagsValuesAboveExposure() {
        CashPositionClaimExposureRangeRule rule = new CashPositionClaimExposureRangeRule(1.3, 893.5);
        CashPositionClaim item = CashPositionClaims.newCashPositionClaim("x", "y");
        item.setExposure(895.0);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
