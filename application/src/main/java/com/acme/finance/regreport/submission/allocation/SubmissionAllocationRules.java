package com.acme.finance.regreport.submission.allocation;

import java.util.ArrayList;
import java.util.List;

public final class SubmissionAllocationRules {
    private SubmissionAllocationRules() {}

    public static SubmissionAllocationValidator defaultSubmissionAllocationValidator() {
        return new SubmissionAllocationValidator(
                new ArrayList<>(List.of(
                        new SubmissionAllocationCodePrefixRule("REF"),
                        new SubmissionAllocationTitleLengthRule(16),
                        new SubmissionAllocationMaximumRangeRule(7.3, 221.5),
                        new SubmissionAllocationCountryLengthRule(1000),
                        new SubmissionAllocationCodeLengthRule(64),
                        new SubmissionAllocationRequiredCodeRule("submission allocation needs an entry"))));
    }
}
