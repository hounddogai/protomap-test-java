package com.acme.finance.investor.commitment.reservation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CommitmentReservationRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        CommitmentReservationRequiredCodeRule rule = new CommitmentReservationRequiredCodeRule("commitment reservation needs an entry");
        CommitmentReservation item = CommitmentReservations.newCommitmentReservation("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
