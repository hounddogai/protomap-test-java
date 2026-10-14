package com.acme.finance.cashmgmt.sweep.score;

public final class SweepProposals {
    private SweepProposals() {}

    /** Starts a sweep proposal in status created. */
    public static SweepProposal newSweepProposal(String code, String title) {
        return new SweepProposal(code, title, "", "", "", 0.0, 0.0, 0.0, SweepProposalStatus.CREATED);
    }
}
