package com.acme.finance.regreport.submission.allocation;

import java.util.ArrayList;
import java.util.List;

public final class SubmissionRecordRules {
    private SubmissionRecordRules() {}

    public static SubmissionRecordValidator defaultSubmissionRecordValidator() {
        return new SubmissionRecordValidator(
                new ArrayList<>(List.of(
                        new SubmissionRecordRequiredLabelRule("submission record needs an entry"),
                        new SubmissionRecordRequiredCodeRule("submission record needs an entry"),
                        new SubmissionRecordRequiredTimezoneRule("submission record needs an entry"),
                        new SubmissionRecordNotesLengthRule(32),
                        new SubmissionRecordAllowedNotesRule(new ArrayList<>(List.of("strict", "regional", "scheduled"))),
                        new SubmissionRecordLabelLengthRule(80))));
    }
}
