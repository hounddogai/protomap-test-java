package com.acme.finance.investor.nav.proposal;

public final class BatchedNavProposals {
    private BatchedNavProposals() {}

    /** Starts a batched nav proposal in status created. */
    public static BatchedNavProposal newBatchedNavProposal(String code, String title) {
        return new BatchedNavProposal(
                code,
                title,
                0,
                0.0,
                0.0,
                "",
                "",
                0.0,
                0,
                "",
                0,
                BatchedNavProposalStatus.CREATED);
    }
}
