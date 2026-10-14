package com.acme.finance.fpna.planversion.proposal;

/** One step of the plan version proposal calculation. */
public interface PlanVersionProposalModifier {
    String describe();

    double adjust(PlanVersionProposal item, double value);
}
