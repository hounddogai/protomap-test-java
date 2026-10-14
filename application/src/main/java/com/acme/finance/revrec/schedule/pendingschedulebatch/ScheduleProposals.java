package com.acme.finance.revrec.schedule.pendingschedulebatch;

public final class ScheduleProposals {
    private ScheduleProposals() {}

    /** Starts a schedule proposal in status proposed. */
    public static ScheduleProposal newScheduleProposal(String code, String label) {
        return new ScheduleProposal(code, label, 0, 0.0, 0, 0, 0, ScheduleProposalStatus.PROPOSED);
    }
}
