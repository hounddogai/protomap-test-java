package com.acme.finance.spendctl.spendlimit.milestone;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CappedSpendLimitReservationRatioRangeRuleTest {
    @Test
    void flagsValuesAboveRatio() {
        CappedSpendLimitReservationRatioRangeRule rule = new CappedSpendLimitReservationRatioRangeRule(1.0, 1098.0);
        CappedSpendLimitReservation item = CappedSpendLimitReservations.newCappedSpendLimitReservation("x", "y");
        item.setRatio(1099.5);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
