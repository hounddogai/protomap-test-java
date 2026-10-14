package com.acme.finance.spendctl.policybreach.ledger;

public final class PolicyBreachProposals {
    private PolicyBreachProposals() {}

    /** Starts a policy breach proposal in status created. */
    public static PolicyBreachProposal newPolicyBreachProposal(String code, String title) {
        return new PolicyBreachProposal(code, title, "", 0, 0, PolicyBreachProposalStatus.CREATED);
    }
}
