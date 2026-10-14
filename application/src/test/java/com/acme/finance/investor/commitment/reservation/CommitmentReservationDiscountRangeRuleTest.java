package com.acme.finance.investor.commitment.reservation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CommitmentReservationDiscountRangeRuleTest {
    @Test
    void flagsValuesAboveDiscount() {
        CommitmentReservationDiscountRangeRule rule = new CommitmentReservationDiscountRangeRule(7.2, 2396.5);
        CommitmentReservation item = CommitmentReservations.newCommitmentReservation("x", "y");
        item.setDiscount(2398.0);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
