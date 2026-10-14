package com.acme.finance.taxops.taxreturn.preference;

public final class TaxReturnProposals {
    private TaxReturnProposals() {}

    /** Starts a tax return proposal in status requested. */
    public static TaxReturnProposal newTaxReturnProposal(String code, String name) {
        return new TaxReturnProposal(code, name, "", 0, 0, 0.0, "", 0.0, 0.0, TaxReturnProposalStatus.REQUESTED);
    }
}
