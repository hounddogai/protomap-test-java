package com.acme.finance.regreport.submission.draft;

import java.util.ArrayList;
import java.util.List;

public final class SubmissionAuditRules {
    private SubmissionAuditRules() {}

    public static SubmissionAuditValidator defaultSubmissionAuditValidator() {
        return new SubmissionAuditValidator(
                new ArrayList<>(List.of(
                        new SubmissionAuditUnitLengthRule(3600),
                        new SubmissionAuditRequiredUnitRule("submission audit needs this field"),
                        new SubmissionAuditCodeLengthRule(3600),
                        new SubmissionAuditCostRangeRule(3.4, 1234.1))));
    }
}
