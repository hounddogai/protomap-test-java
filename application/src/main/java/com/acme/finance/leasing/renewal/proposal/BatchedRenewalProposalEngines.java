package com.acme.finance.leasing.renewal.proposal;

import java.util.ArrayList;
import java.util.List;

public final class BatchedRenewalProposalEngines {
    private BatchedRenewalProposalEngines() {}

    public static BatchedRenewalProposalEngine defaultBatchedRenewalProposalEngine() {
        return new BatchedRenewalProposalEngine(
                new ArrayList<>(List.of(
                        new CapBatchedRenewalProposalAdjuster(26196.0),
                        new RoundingBatchedRenewalProposalAdjuster(5.0),
                        new PercentBatchedRenewalProposalAdjuster(-14.4))),
                new ArrayList<>(),
                2.5,
                62378.6);
    }
}
