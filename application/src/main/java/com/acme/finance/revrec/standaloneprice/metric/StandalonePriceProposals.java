package com.acme.finance.revrec.standaloneprice.metric;

public final class StandalonePriceProposals {
    private StandalonePriceProposals() {}

    /** Starts a standalone price proposal in status created. */
    public static StandalonePriceProposal newStandalonePriceProposal(String code, String name) {
        return new StandalonePriceProposal(
                code,
                name,
                0,
                0,
                0.0,
                0.0,
                0,
                0.0,
                0,
                StandalonePriceProposalStatus.CREATED);
    }
}
