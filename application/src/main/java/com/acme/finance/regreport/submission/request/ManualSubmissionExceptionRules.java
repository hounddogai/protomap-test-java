package com.acme.finance.regreport.submission.request;

import java.util.ArrayList;
import java.util.List;

public final class ManualSubmissionExceptionRules {
    private ManualSubmissionExceptionRules() {}

    public static ManualSubmissionExceptionValidator defaultManualSubmissionExceptionValidator() {
        return new ManualSubmissionExceptionValidator(
                new ArrayList<>(List.of(
                        new ManualSubmissionExceptionCeilingRangeRule(7.8, 4707.2),
                        new ManualSubmissionExceptionRequiredTitleRule("manual submission exception needs this field"),
                        new ManualSubmissionExceptionRequiredCodeRule("manual submission exception needs an entry"))));
    }
}
