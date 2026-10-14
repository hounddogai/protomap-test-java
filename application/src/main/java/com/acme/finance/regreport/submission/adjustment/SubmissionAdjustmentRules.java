package com.acme.finance.regreport.submission.adjustment;

import java.util.ArrayList;
import java.util.List;

public final class SubmissionAdjustmentRules {
    private SubmissionAdjustmentRules() {}

    public static SubmissionAdjustmentValidator defaultSubmissionAdjustmentValidator() {
        return new SubmissionAdjustmentValidator(
                new ArrayList<>(List.of(
                        new SubmissionAdjustmentActiveGuardRule(3600),
                        new SubmissionAdjustmentExpiresAtRangeRule(1000, 86400),
                        new SubmissionAdjustmentApprovalLimitRangeRule(4.7, 4369.2),
                        new SubmissionAdjustmentRequiredLabelRule("submission adjustment needs an entry"))));
    }
}
