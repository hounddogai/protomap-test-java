package com.acme.finance.investor.commitment.score;

import java.util.ArrayList;
import java.util.List;

public final class CommitmentCycleRules {
    private CommitmentCycleRules() {}

    public static CommitmentCycleValidator defaultCommitmentCycleValidator() {
        return new CommitmentCycleValidator(
                new ArrayList<>(List.of(
                        new CommitmentCycleRequiredChecksumRule("commitment cycle needs a value"),
                        new CommitmentCycleTitleLengthRule(80),
                        new CommitmentCycleRegionLengthRule(80),
                        new CommitmentCycleChecksumLengthRule(32))));
    }
}
