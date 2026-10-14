package com.acme.finance.revrec.billing.template;

public final class BillingProposals {
    private BillingProposals() {}

    /** Starts a billing proposal in status planned. */
    public static BillingProposal newBillingProposal(String code, String title) {
        return new BillingProposal(code, title, "", 0.0, "", 0.0, BillingProposalStatus.PLANNED);
    }
}
