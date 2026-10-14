package com.acme.finance.cashmgmt.cashposition.request;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CashPositionCheckpointBookingDateRangeRuleTest {
    @Test
    void flagsValuesAboveBookingDate() {
        CashPositionCheckpointBookingDateRangeRule rule = new CashPositionCheckpointBookingDateRangeRule(64, 80);
        CashPositionCheckpoint item = CashPositionCheckpoints.newCashPositionCheckpoint("x", "y");
        item.setBookingDate(81);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
