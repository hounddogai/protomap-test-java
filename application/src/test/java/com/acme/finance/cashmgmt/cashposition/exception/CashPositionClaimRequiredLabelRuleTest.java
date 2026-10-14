package com.acme.finance.cashmgmt.cashposition.exception;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CashPositionClaimRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        CashPositionClaimRequiredLabelRule rule = new CashPositionClaimRequiredLabelRule("cash position claim needs this field");
        CashPositionClaim item = CashPositionClaims.newCashPositionClaim("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
