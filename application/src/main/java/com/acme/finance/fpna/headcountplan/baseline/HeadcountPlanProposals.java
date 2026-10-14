package com.acme.finance.fpna.headcountplan.baseline;

public final class HeadcountPlanProposals {
    private HeadcountPlanProposals() {}

    /** Starts a headcount plan proposal in status requested. */
    public static HeadcountPlanProposal newHeadcountPlanProposal(String code, String name) {
        return new HeadcountPlanProposal(
                code,
                name,
                0.0,
                "",
                "",
                0,
                "",
                "",
                "",
                "",
                HeadcountPlanProposalStatus.REQUESTED);
    }
}
