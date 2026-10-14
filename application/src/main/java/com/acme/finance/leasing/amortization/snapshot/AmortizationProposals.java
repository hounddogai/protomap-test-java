package com.acme.finance.leasing.amortization.snapshot;

public final class AmortizationProposals {
    private AmortizationProposals() {}

    /** Starts a amortization proposal in status draft. */
    public static AmortizationProposal newAmortizationProposal(String code, String label) {
        return new AmortizationProposal(code, label, "", 0.0, "", "", false, 0, 0.0, AmortizationProposalStatus.DRAFT);
    }
}
