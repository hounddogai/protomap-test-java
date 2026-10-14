package com.acme.finance.cashmgmt.cashposition.agreement;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CashPositionReservationCostCenterLengthRuleTest {
    @Test
    void flagsALongCostCenter() {
        CashPositionReservationCostCenterLengthRule rule = new CashPositionReservationCostCenterLengthRule(32);
        CashPositionReservation item = CashPositionReservations.newCashPositionReservation("x", "y");
        item.setCostCenter("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCostCenter("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
