package com.acme.finance.regreport.submission.cycle;

import java.util.ArrayList;
import java.util.List;

public final class GlobalSubmissionCycleRules {
    private GlobalSubmissionCycleRules() {}

    public static GlobalSubmissionCycleValidator defaultGlobalSubmissionCycleValidator() {
        return new GlobalSubmissionCycleValidator(
                new ArrayList<>(List.of(
                        new GlobalSubmissionCycleCodePrefixRule("OPS"),
                        new GlobalSubmissionCycleMinimumRangeRule(0.7, 1349.0),
                        new GlobalSubmissionCycleLabelLengthRule(86400),
                        new GlobalSubmissionCycleActiveGuardRule(8.2))));
    }
}
