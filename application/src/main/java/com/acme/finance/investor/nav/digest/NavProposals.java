package com.acme.finance.investor.nav.digest;

public final class NavProposals {
    private NavProposals() {}

    /** Starts a nav proposal in status requested. */
    public static NavProposal newNavProposal(String code, String title) {
        return new NavProposal(code, title, 0.0, 0, 0, 0, 0, NavProposalStatus.REQUESTED);
    }
}
