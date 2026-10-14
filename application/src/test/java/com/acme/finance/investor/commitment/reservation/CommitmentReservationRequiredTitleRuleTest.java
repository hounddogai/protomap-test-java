package com.acme.finance.investor.commitment.reservation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CommitmentReservationRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        CommitmentReservationRequiredTitleRule rule = new CommitmentReservationRequiredTitleRule("commitment reservation needs this field");
        CommitmentReservation item = CommitmentReservations.newCommitmentReservation("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
