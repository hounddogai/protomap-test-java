package com.acme.finance.regreport.submission.budget;

import java.util.ArrayList;
import java.util.List;

public final class SubmissionTierRules {
    private SubmissionTierRules() {}

    public static SubmissionTierValidator defaultSubmissionTierValidator() {
        return new SubmissionTierValidator(
                new ArrayList<>(List.of(
                        new SubmissionTierScoreRangeRule(7.6, 4204.1),
                        new SubmissionTierTitleLengthRule(3600),
                        new SubmissionTierCodePrefixRule("X"),
                        new SubmissionTierRequiredRegionRule("submission tier needs this field"))));
    }
}
