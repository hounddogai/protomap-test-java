package com.acme.finance.regreport.submission.adjustment;

import java.util.ArrayList;
import java.util.List;

public final class SubmissionPlanRules {
    private SubmissionPlanRules() {}

    public static SubmissionPlanValidator defaultSubmissionPlanValidator() {
        return new SubmissionPlanValidator(
                new ArrayList<>(List.of(
                        new SubmissionPlanWeightRangeRule(3.1, 1798.2),
                        new SubmissionPlanRequiredCodeRule("submission plan needs an entry"),
                        new SubmissionPlanCodeLengthRule(120),
                        new SubmissionPlanRequiredNameRule("submission plan needs an entry"),
                        new SubmissionPlanAllowedCodeRule(new ArrayList<>(List.of("fallback", "manual", "global"))))));
    }
}
