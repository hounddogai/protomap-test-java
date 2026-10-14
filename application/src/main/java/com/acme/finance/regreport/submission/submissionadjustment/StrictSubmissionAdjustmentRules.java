package com.acme.finance.regreport.submission.submissionadjustment;

import java.util.ArrayList;
import java.util.List;

public final class StrictSubmissionAdjustmentRules {
    private StrictSubmissionAdjustmentRules() {}

    public static StrictSubmissionAdjustmentValidator defaultStrictSubmissionAdjustmentValidator() {
        return new StrictSubmissionAdjustmentValidator(
                new ArrayList<>(List.of(
                        new StrictSubmissionAdjustmentAllowedCodeRule(new ArrayList<>(List.of("capped", "strict"))),
                        new StrictSubmissionAdjustmentRequiredCodeRule("strict submission adjustment needs an entry"),
                        new StrictSubmissionAdjustmentRequiredChannelRule("strict submission adjustment needs a value"),
                        new StrictSubmissionAdjustmentCodePrefixRule("OPS"),
                        new StrictSubmissionAdjustmentCodeLengthRule(86400))));
    }
}
