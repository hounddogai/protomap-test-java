package com.acme.finance.fpna.variance.profile;

import java.util.ArrayList;
import java.util.List;

public final class PendingVariancePolicyRules {
    private PendingVariancePolicyRules() {}

    public static PendingVariancePolicyValidator defaultPendingVariancePolicyValidator() {
        return new PendingVariancePolicyValidator(
                new ArrayList<>(List.of(
                        new PendingVariancePolicyCodePrefixRule("Q"),
                        new PendingVariancePolicyRequiredCodeRule("pending variance policy needs this field"),
                        new PendingVariancePolicyTitleLengthRule(80),
                        new PendingVariancePolicyDurationMinutesRangeRule(16, 255),
                        new PendingVariancePolicyRequiredTitleRule("pending variance policy needs a value"))));
    }
}
