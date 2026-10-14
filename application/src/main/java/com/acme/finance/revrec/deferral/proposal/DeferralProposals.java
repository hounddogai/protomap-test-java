package com.acme.finance.revrec.deferral.proposal;

public final class DeferralProposals {
    private DeferralProposals() {}

    /** Starts a deferral proposal in status planned. */
    public static DeferralProposal newDeferralProposal(String code, String name) {
        return new DeferralProposal(code, name, 0.0, 0.0, 0, "", "", DeferralProposalStatus.PLANNED);
    }
}
