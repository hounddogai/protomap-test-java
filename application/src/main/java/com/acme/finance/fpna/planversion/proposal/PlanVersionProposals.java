package com.acme.finance.fpna.planversion.proposal;

public final class PlanVersionProposals {
    private PlanVersionProposals() {}

    /** Starts a plan version proposal in status created. */
    public static PlanVersionProposal newPlanVersionProposal(String code, String name) {
        return new PlanVersionProposal(code, name, 0.0, "", 0, PlanVersionProposalStatus.CREATED);
    }
}
