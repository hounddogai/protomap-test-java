package com.acme.finance.leasing.lease.notice;

public final class LeaseProposals {
    private LeaseProposals() {}

    /** Starts a lease proposal in status planned. */
    public static LeaseProposal newLeaseProposal(String code, String name) {
        return new LeaseProposal(code, name, 0, 0, "", "", 0.0, false, 0, "", LeaseProposalStatus.PLANNED);
    }
}
