package com.acme.finance.revrec.standaloneprice.estimate;

public final class DefaultStandalonePriceProposals {
    private DefaultStandalonePriceProposals() {}

    /** Starts a default standalone price proposal in status open. */
    public static DefaultStandalonePriceProposal newDefaultStandalonePriceProposal(String code, String label) {
        return new DefaultStandalonePriceProposal(
                code,
                label,
                "",
                0.0,
                "",
                0,
                0,
                0,
                0,
                0.0,
                0.0,
                DefaultStandalonePriceProposalStatus.OPEN);
    }
}
