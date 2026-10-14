package com.acme.finance.revrec.schedule.pendingschedulebatch;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScheduleProposalVersionRangeRuleTest {
    @Test
    void flagsValuesAboveVersion() {
        ScheduleProposalVersionRangeRule rule = new ScheduleProposalVersionRangeRule(80, 1000);
        ScheduleProposal item = ScheduleProposals.newScheduleProposal("x", "y");
        item.setVersion(1001);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
