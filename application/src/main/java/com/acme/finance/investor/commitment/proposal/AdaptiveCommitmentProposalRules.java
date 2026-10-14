package com.acme.finance.investor.commitment.proposal;

import java.util.ArrayList;
import java.util.List;

public final class AdaptiveCommitmentProposalRules {
    private AdaptiveCommitmentProposalRules() {}

    public static AdaptiveCommitmentProposalValidator defaultAdaptiveCommitmentProposalValidator() {
        return new AdaptiveCommitmentProposalValidator(
                new ArrayList<>(List.of(
                        new AdaptiveCommitmentProposalCodeLengthRule(64),
                        new AdaptiveCommitmentProposalAllowedCodeRule(new ArrayList<>(List.of("batched"))),
                        new AdaptiveCommitmentProposalRequiredLabelRule("adaptive commitment proposal needs a value"),
                        new AdaptiveCommitmentProposalRequiredRegionRule("adaptive commitment proposal needs an entry"),
                        new AdaptiveCommitmentProposalCodePrefixRule("Q"))));
    }
}
