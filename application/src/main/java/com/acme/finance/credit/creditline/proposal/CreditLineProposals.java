package com.acme.finance.credit.creditline.proposal;

public final class CreditLineProposals {
    private CreditLineProposals() {}

    /** Starts a credit line proposal in status planned. */
    public static CreditLineProposal newCreditLineProposal(String code, String title) {
        return new CreditLineProposal(code, title, 0, 0, 0, "", CreditLineProposalStatus.PLANNED);
    }
}
