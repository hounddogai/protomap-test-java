package com.acme.finance.closeops.consolidation.profile;

public final class ConsolidationProposals {
    private ConsolidationProposals() {}

    /** Starts a consolidation proposal in status proposed. */
    public static ConsolidationProposal newConsolidationProposal(String code, String label) {
        return new ConsolidationProposal(
                code,
                label,
                0.0,
                "",
                "",
                0,
                0,
                0,
                0,
                "",
                0.0,
                ConsolidationProposalStatus.PROPOSED);
    }
}
