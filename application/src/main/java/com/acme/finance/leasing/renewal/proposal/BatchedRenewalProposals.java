package com.acme.finance.leasing.renewal.proposal;

import java.util.ArrayList;

public final class BatchedRenewalProposals {
    private BatchedRenewalProposals() {}

    /** Starts a batched renewal proposal in status created. */
    public static BatchedRenewalProposal newBatchedRenewalProposal(String code, String title) {
        return new BatchedRenewalProposal(
                code,
                title,
                "",
                new ArrayList<>(),
                0.0,
                0.0,
                "",
                "",
                "",
                "",
                0.0,
                BatchedRenewalProposalStatus.CREATED);
    }
}
