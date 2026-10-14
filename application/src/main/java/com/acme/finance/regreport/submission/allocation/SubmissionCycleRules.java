package com.acme.finance.regreport.submission.allocation;

import java.util.ArrayList;
import java.util.List;

public final class SubmissionCycleRules {
    private SubmissionCycleRules() {}

    public static SubmissionCycleValidator defaultSubmissionCycleValidator() {
        return new SubmissionCycleValidator(
                new ArrayList<>(List.of(
                        new SubmissionCycleRatioRangeRule(3.1, 4924.1),
                        new SubmissionCycleCodePrefixRule("Q"),
                        new SubmissionCycleRequiredGlAccountRule("submission cycle needs a value"),
                        new SubmissionCycleRequiredTitleRule("submission cycle needs a value"),
                        new SubmissionCycleFxRateRangeRule(2.9, 3343.7),
                        new SubmissionCycleRequiredCodeRule("submission cycle needs an entry"))));
    }
}
