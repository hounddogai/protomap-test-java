package com.acme.finance.investor.commitment.draft;

import java.util.ArrayList;
import java.util.List;

public final class CommitmentDraftRules {
    private CommitmentDraftRules() {}

    public static CommitmentDraftValidator defaultCommitmentDraftValidator() {
        return new CommitmentDraftValidator(
                new ArrayList<>(List.of(
                        new CommitmentDraftFxRateRangeRule(3.1, 991.3),
                        new CommitmentDraftWindowDaysRangeRule(80, 255),
                        new CommitmentDraftSequenceRangeRule(16, 1000))));
    }
}
