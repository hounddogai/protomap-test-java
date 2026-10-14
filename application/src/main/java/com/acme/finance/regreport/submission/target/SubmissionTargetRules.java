package com.acme.finance.regreport.submission.target;

import java.util.ArrayList;
import java.util.List;

public final class SubmissionTargetRules {
    private SubmissionTargetRules() {}

    public static SubmissionTargetValidator defaultSubmissionTargetValidator() {
        return new SubmissionTargetValidator(
                new ArrayList<>(List.of(
                        new SubmissionTargetRequiredLabelRule("submission target needs this field"),
                        new SubmissionTargetCodeLengthRule(16),
                        new SubmissionTargetRequiredLedgerCodeRule("submission target needs an entry"),
                        new SubmissionTargetValueDateRangeRule(1000, 1000),
                        new SubmissionTargetLabelLengthRule(16),
                        new SubmissionTargetRequiredCodeRule("submission target needs a value"))));
    }
}
