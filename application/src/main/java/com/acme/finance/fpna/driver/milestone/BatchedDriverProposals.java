package com.acme.finance.fpna.driver.milestone;

public final class BatchedDriverProposals {
    private BatchedDriverProposals() {}

    /** Starts a batched driver proposal in status proposed. */
    public static BatchedDriverProposal newBatchedDriverProposal(String code, String title) {
        return new BatchedDriverProposal(code, title, 0.0, 0, "", "", 0.0, "", BatchedDriverProposalStatus.PROPOSED);
    }
}
