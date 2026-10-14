package com.acme.finance.closeops.consolidation.segment;

public final class TieredConsolidationProposals {
    private TieredConsolidationProposals() {}

    /** Starts a tiered consolidation proposal in status proposed. */
    public static TieredConsolidationProposal newTieredConsolidationProposal(String code, String name) {
        return new TieredConsolidationProposal(
                code,
                name,
                "",
                "",
                "",
                "",
                "",
                0.0,
                0.0,
                0.0,
                TieredConsolidationProposalStatus.PROPOSED);
    }
}
