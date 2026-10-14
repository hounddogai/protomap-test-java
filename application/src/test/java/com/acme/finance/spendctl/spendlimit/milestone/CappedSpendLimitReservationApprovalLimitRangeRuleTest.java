package com.acme.finance.spendctl.spendlimit.milestone;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CappedSpendLimitReservationApprovalLimitRangeRuleTest {
    @Test
    void flagsValuesAboveApprovalLimit() {
        CappedSpendLimitReservationApprovalLimitRangeRule rule = new CappedSpendLimitReservationApprovalLimitRangeRule(5.8, 2649.6);
        CappedSpendLimitReservation item = CappedSpendLimitReservations.newCappedSpendLimitReservation("x", "y");
        item.setApprovalLimit(2651.1);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
