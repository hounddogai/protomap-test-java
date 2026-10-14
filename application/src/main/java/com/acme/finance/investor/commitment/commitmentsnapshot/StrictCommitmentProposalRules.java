package com.acme.finance.investor.commitment.commitmentsnapshot;

import java.util.ArrayList;
import java.util.List;

public final class StrictCommitmentProposalRules {
    private StrictCommitmentProposalRules() {}

    public static StrictCommitmentProposalValidator defaultStrictCommitmentProposalValidator() {
        return new StrictCommitmentProposalValidator(
                new ArrayList<>(List.of(
                        new StrictCommitmentProposalMaximumRangeRule(2.8, 4051.9),
                        new StrictCommitmentProposalCodeLengthRule(16),
                        new StrictCommitmentProposalAllowedCodeRule(new ArrayList<>(List.of("global"))))));
    }
}
