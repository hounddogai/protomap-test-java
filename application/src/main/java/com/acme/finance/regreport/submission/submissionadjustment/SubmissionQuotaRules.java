package com.acme.finance.regreport.submission.submissionadjustment;

import java.util.ArrayList;
import java.util.List;

public final class SubmissionQuotaRules {
    private SubmissionQuotaRules() {}

    public static SubmissionQuotaValidator defaultSubmissionQuotaValidator() {
        return new SubmissionQuotaValidator(
                new ArrayList<>(List.of(
                        new SubmissionQuotaCodePrefixRule("OPS"),
                        new SubmissionQuotaLimitRangeRule(32, 80),
                        new SubmissionQuotaPinnedGuardRule(64),
                        new SubmissionQuotaLabelLengthRule(32),
                        new SubmissionQuotaAllowedLabelRule(new ArrayList<>(List.of("fallback", "primary", "weighted"))),
                        new SubmissionQuotaCodeLengthRule(120))));
    }
}
