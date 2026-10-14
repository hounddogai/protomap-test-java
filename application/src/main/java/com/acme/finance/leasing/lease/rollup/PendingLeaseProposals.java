package com.acme.finance.leasing.lease.rollup;

public final class PendingLeaseProposals {
    private PendingLeaseProposals() {}

    /** Starts a pending lease proposal in status new. */
    public static PendingLeaseProposal newPendingLeaseProposal(String code, String title) {
        return new PendingLeaseProposal(
                code,
                title,
                0.0,
                0.0,
                0,
                0,
                false,
                0.0,
                "",
                "",
                PendingLeaseProposalStatus.NEW);
    }
}
