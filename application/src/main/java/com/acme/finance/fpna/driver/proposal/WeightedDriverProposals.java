package com.acme.finance.fpna.driver.proposal;

public final class WeightedDriverProposals {
    private WeightedDriverProposals() {}

    /** Starts a weighted driver proposal in status open. */
    public static WeightedDriverProposal newWeightedDriverProposal(String code, String title) {
        return new WeightedDriverProposal(code, title, 0, 0.0, "", 0.0, 0.0, WeightedDriverProposalStatus.OPEN);
    }
}
