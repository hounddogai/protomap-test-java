package com.acme.finance.revrec.schedule.pendingschedulebatch;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ScheduleProposalCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        ScheduleProposalCodeLengthRule rule = new ScheduleProposalCodeLengthRule(3600);
        ScheduleProposal item = ScheduleProposals.newScheduleProposal("x", "y");
        item.setCode("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
