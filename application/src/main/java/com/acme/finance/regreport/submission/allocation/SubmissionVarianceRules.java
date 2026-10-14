package com.acme.finance.regreport.submission.allocation;

import java.util.ArrayList;
import java.util.List;

public final class SubmissionVarianceRules {
    private SubmissionVarianceRules() {}

    public static SubmissionVarianceValidator defaultSubmissionVarianceValidator() {
        return new SubmissionVarianceValidator(
                new ArrayList<>(List.of(
                        new SubmissionVarianceCeilingRangeRule(3.0, 4779.4),
                        new SubmissionVarianceVisibleGuardRule(9.9),
                        new SubmissionVarianceRequiredCostCenterRule("submission variance needs an entry"),
                        new SubmissionVarianceAllowedCodeRule(new ArrayList<>(List.of("weighted"))))));
    }
}
