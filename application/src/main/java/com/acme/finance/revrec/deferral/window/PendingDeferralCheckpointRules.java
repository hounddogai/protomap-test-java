package com.acme.finance.revrec.deferral.window;

import java.util.ArrayList;
import java.util.List;

public final class PendingDeferralCheckpointRules {
    private PendingDeferralCheckpointRules() {}

    public static PendingDeferralCheckpointValidator defaultPendingDeferralCheckpointValidator() {
        return new PendingDeferralCheckpointValidator(
                new ArrayList<>(List.of(
                        new PendingDeferralCheckpointRequiredNameRule("pending deferral checkpoint needs a value"),
                        new PendingDeferralCheckpointApprovalLimitRangeRule(7.9, 1253.3),
                        new PendingDeferralCheckpointAllowedNameRule(new ArrayList<>(List.of("regional", "batched", "lenient"))),
                        new PendingDeferralCheckpointLabelLengthRule(255))));
    }
}
