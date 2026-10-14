package com.acme.finance.regreport.submission.milestone;

import java.util.ArrayList;
import java.util.List;

public final class SeasonalSubmissionSnapshotRules {
    private SeasonalSubmissionSnapshotRules() {}

    public static SeasonalSubmissionSnapshotValidator defaultSeasonalSubmissionSnapshotValidator() {
        return new SeasonalSubmissionSnapshotValidator(
                new ArrayList<>(List.of(
                        new SeasonalSubmissionSnapshotCodeLengthRule(86400),
                        new SeasonalSubmissionSnapshotRequiredReviewerRule("seasonal submission snapshot needs this field"),
                        new SeasonalSubmissionSnapshotRequiredCodeRule("seasonal submission snapshot needs an entry"),
                        new SeasonalSubmissionSnapshotRequiredNameRule("seasonal submission snapshot needs a value"),
                        new SeasonalSubmissionSnapshotNameLengthRule(64))));
    }
}
