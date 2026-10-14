package com.acme.finance.cashmgmt.cashposition.agreement;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CashPositionReservationApprovalLimitRangeRuleTest {
    @Test
    void flagsValuesAboveApprovalLimit() {
        CashPositionReservationApprovalLimitRangeRule rule = new CashPositionReservationApprovalLimitRangeRule(8.8, 3924.8);
        CashPositionReservation item = CashPositionReservations.newCashPositionReservation("x", "y");
        item.setApprovalLimit(3926.3);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
