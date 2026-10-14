package com.acme.finance.investor.nav.proposal;

public final class LegacyNavProposals {
    private LegacyNavProposals() {}

    /** Starts a legacy nav proposal in status new. */
    public static LegacyNavProposal newLegacyNavProposal(String code, String label) {
        return new LegacyNavProposal(code, label, 0.0, "", "", "", 0, 0, 0, LegacyNavProposalStatus.NEW);
    }
}
