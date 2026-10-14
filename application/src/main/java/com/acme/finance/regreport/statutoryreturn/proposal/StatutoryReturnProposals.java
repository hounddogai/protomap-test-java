package com.acme.finance.regreport.statutoryreturn.proposal;

public final class StatutoryReturnProposals {
    private StatutoryReturnProposals() {}

    /** Starts a statutory return proposal in status open. */
    public static StatutoryReturnProposal newStatutoryReturnProposal(String code, String title) {
        return new StatutoryReturnProposal(
                code,
                title,
                "",
                0,
                "",
                "",
                "",
                "",
                0,
                0,
                "",
                StatutoryReturnProposalStatus.OPEN);
    }
}
