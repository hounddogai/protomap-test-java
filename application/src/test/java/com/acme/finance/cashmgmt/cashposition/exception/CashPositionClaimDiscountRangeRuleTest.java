package com.acme.finance.cashmgmt.cashposition.exception;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CashPositionClaimDiscountRangeRuleTest {
    @Test
    void flagsValuesAboveDiscount() {
        CashPositionClaimDiscountRangeRule rule = new CashPositionClaimDiscountRangeRule(6.1, 4108.7);
        CashPositionClaim item = CashPositionClaims.newCashPositionClaim("x", "y");
        item.setDiscount(4110.2);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
