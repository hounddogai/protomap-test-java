package com.acme.finance.leasing.paymentschedule.proposal;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ScheduledPaymentScheduleProposalNotesLengthRuleTest {
    @Test
    void flagsALongNotes() {
        ScheduledPaymentScheduleProposalNotesLengthRule rule = new ScheduledPaymentScheduleProposalNotesLengthRule(1000);
        ScheduledPaymentScheduleProposal item = ScheduledPaymentScheduleProposals.newScheduledPaymentScheduleProposal("x", "y");
        item.setNotes("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setNotes("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
