package com.acme.finance.regreport.submission.exception;

import java.util.ArrayList;
import java.util.List;

public final class SubmissionSegmentRules {
    private SubmissionSegmentRules() {}

    public static SubmissionSegmentValidator defaultSubmissionSegmentValidator() {
        return new SubmissionSegmentValidator(
                new ArrayList<>(List.of(
                        new SubmissionSegmentAmountRangeRule(3.0, 1668.1),
                        new SubmissionSegmentEntityCodeLengthRule(1000),
                        new SubmissionSegmentCodePrefixRule("Q"),
                        new SubmissionSegmentRequiredEntityCodeRule("submission segment needs this field"),
                        new SubmissionSegmentChannelLengthRule(64),
                        new SubmissionSegmentCodeLengthRule(255))));
    }
}
