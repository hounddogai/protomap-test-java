package com.acme.finance.investor.commitment.reservation;

import java.util.ArrayList;
import java.util.List;

public final class GlobalCommitmentProposalRules {
    private GlobalCommitmentProposalRules() {}

    public static GlobalCommitmentProposalValidator defaultGlobalCommitmentProposalValidator() {
        return new GlobalCommitmentProposalValidator(
                new ArrayList<>(List.of(
                        new GlobalCommitmentProposalScoreRangeRule(2.7, 3711.4),
                        new GlobalCommitmentProposalTitleLengthRule(64),
                        new GlobalCommitmentProposalRequiredTitleRule("global commitment proposal needs a value"),
                        new GlobalCommitmentProposalRatioRangeRule(6.2, 3555.9))));
    }
}
