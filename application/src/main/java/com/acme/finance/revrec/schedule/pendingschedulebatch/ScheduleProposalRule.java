package com.acme.finance.revrec.schedule.pendingschedulebatch;

import java.util.List;

/** A rule a schedule proposal must pass. Check returns its problems, or none. */
public interface ScheduleProposalRule {
    List<String> check(ScheduleProposal item);
}
