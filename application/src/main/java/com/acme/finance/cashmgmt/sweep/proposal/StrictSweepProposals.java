package com.acme.finance.cashmgmt.sweep.proposal;

public final class StrictSweepProposals {
    private StrictSweepProposals() {}

    /** Starts a strict sweep proposal in status new. */
    public static StrictSweepProposal newStrictSweepProposal(String code, String title) {
        return new StrictSweepProposal(code, title, "", 0.0, "", StrictSweepProposalStatus.NEW);
    }
}
