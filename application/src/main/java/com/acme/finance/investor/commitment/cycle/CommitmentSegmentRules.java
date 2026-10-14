package com.acme.finance.investor.commitment.cycle;

import java.util.ArrayList;
import java.util.List;

public final class CommitmentSegmentRules {
    private CommitmentSegmentRules() {}

    public static CommitmentSegmentValidator defaultCommitmentSegmentValidator() {
        return new CommitmentSegmentValidator(
                new ArrayList<>(List.of(
                        new CommitmentSegmentThresholdRangeRule(8.7, 4325.7),
                        new CommitmentSegmentCodeLengthRule(255),
                        new CommitmentSegmentRequiredLabelRule("commitment segment needs this field"),
                        new CommitmentSegmentCodePrefixRule("REF"),
                        new CommitmentSegmentStartsAtRangeRule(255, 255),
                        new CommitmentSegmentChecksumLengthRule(120))));
    }
}
