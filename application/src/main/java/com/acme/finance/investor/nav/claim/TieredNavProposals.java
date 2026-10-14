package com.acme.finance.investor.nav.claim;

public final class TieredNavProposals {
    private TieredNavProposals() {}

    /** Starts a tiered nav proposal in status draft. */
    public static TieredNavProposal newTieredNavProposal(String code, String name) {
        return new TieredNavProposal(code, name, 0.0, 0.0, "", 0, "", "", TieredNavProposalStatus.DRAFT);
    }
}
