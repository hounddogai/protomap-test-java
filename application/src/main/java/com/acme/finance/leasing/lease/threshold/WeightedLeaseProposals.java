package com.acme.finance.leasing.lease.threshold;

public final class WeightedLeaseProposals {
    private WeightedLeaseProposals() {}

    /** Starts a weighted lease proposal in status new. */
    public static WeightedLeaseProposal newWeightedLeaseProposal(String code, String name) {
        return new WeightedLeaseProposal(code, name, "", 0, 0, 0.0, 0.0, "", WeightedLeaseProposalStatus.NEW);
    }
}
