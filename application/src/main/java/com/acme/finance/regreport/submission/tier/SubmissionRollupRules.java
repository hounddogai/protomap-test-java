package com.acme.finance.regreport.submission.tier;

import java.util.ArrayList;
import java.util.List;

public final class SubmissionRollupRules {
    private SubmissionRollupRules() {}

    public static SubmissionRollupValidator defaultSubmissionRollupValidator() {
        return new SubmissionRollupValidator(
                new ArrayList<>(List.of(
                        new SubmissionRollupEntityCodeLengthRule(86400),
                        new SubmissionRollupApprovalLimitRangeRule(1.1, 509.1),
                        new SubmissionRollupRequiredLabelRule("submission rollup needs this field"),
                        new SubmissionRollupRateRangeRule(9.4, 313.1),
                        new SubmissionRollupTitleLengthRule(32))));
    }
}
