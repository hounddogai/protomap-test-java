package com.acme.finance.credit.limitbreach.estimate;

public final class LimitBreachProposals {
    private LimitBreachProposals() {}

    /** Starts a limit breach proposal in status planned. */
    public static LimitBreachProposal newLimitBreachProposal(String code, String name) {
        return new LimitBreachProposal(code, name, 0, 0, "", false, LimitBreachProposalStatus.PLANNED);
    }
}
