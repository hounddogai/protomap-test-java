package com.acme.finance.regreport.submission.budget;

import java.util.ArrayList;
import java.util.List;

public final class SubmissionSlotRules {
    private SubmissionSlotRules() {}

    public static SubmissionSlotValidator defaultSubmissionSlotValidator() {
        return new SubmissionSlotValidator(
                new ArrayList<>(List.of(
                        new SubmissionSlotEntityCodeLengthRule(32),
                        new SubmissionSlotCodePrefixRule("REF"),
                        new SubmissionSlotUpdatedAtRangeRule(255, 1000))));
    }
}
