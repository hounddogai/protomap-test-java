package com.acme.finance.regreport.submission.draft;

import java.util.ArrayList;
import java.util.List;

public final class WeightedSubmissionCycleRules {
    private WeightedSubmissionCycleRules() {}

    public static WeightedSubmissionCycleValidator defaultWeightedSubmissionCycleValidator() {
        return new WeightedSubmissionCycleValidator(
                new ArrayList<>(List.of(
                        new WeightedSubmissionCycleRateRangeRule(4.6, 2492.3),
                        new WeightedSubmissionCycleTitleLengthRule(64),
                        new WeightedSubmissionCycleRequiredLedgerCodeRule("weighted submission cycle needs an entry"))));
    }
}
