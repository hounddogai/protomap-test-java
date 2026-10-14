package com.acme.finance.regreport.submission.reservation;

import java.util.ArrayList;
import java.util.List;

public final class SubmissionSnapshotRules {
    private SubmissionSnapshotRules() {}

    public static SubmissionSnapshotValidator defaultSubmissionSnapshotValidator() {
        return new SubmissionSnapshotValidator(
                new ArrayList<>(List.of(
                        new SubmissionSnapshotRequiredCountryRule("submission snapshot needs this field"),
                        new SubmissionSnapshotAllowedNameRule(new ArrayList<>(List.of("global"))),
                        new SubmissionSnapshotSequenceRangeRule(80, 1000),
                        new SubmissionSnapshotRequiredNameRule("submission snapshot needs this field"),
                        new SubmissionSnapshotCodePrefixRule("ACM"))));
    }
}
