package com.acme.finance.revrec.schedule.pendingschedulebatch;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScheduleProposalGraceDaysRangeRuleTest {
    @Test
    void flagsValuesAboveGraceDays() {
        ScheduleProposalGraceDaysRangeRule rule = new ScheduleProposalGraceDaysRangeRule(86400, 86400);
        ScheduleProposal item = ScheduleProposals.newScheduleProposal("x", "y");
        item.setGraceDays(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
