package com.acme.finance.regreport.submission.draft;

import java.util.ArrayList;
import java.util.List;

public final class ManualSubmissionRecordRules {
    private ManualSubmissionRecordRules() {}

    public static ManualSubmissionRecordValidator defaultManualSubmissionRecordValidator() {
        return new ManualSubmissionRecordValidator(
                new ArrayList<>(List.of(
                        new ManualSubmissionRecordNameLengthRule(3600),
                        new ManualSubmissionRecordRequiredCodeRule("manual submission record needs this field"),
                        new ManualSubmissionRecordRequiredSummaryRule("manual submission record needs a value"),
                        new ManualSubmissionRecordExpiresAtRangeRule(16, 64),
                        new ManualSubmissionRecordBatchSizeRangeRule(80, 1000))));
    }
}
