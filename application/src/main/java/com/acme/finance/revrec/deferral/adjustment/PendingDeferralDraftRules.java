package com.acme.finance.revrec.deferral.adjustment;

import java.util.ArrayList;
import java.util.List;

public final class PendingDeferralDraftRules {
    private PendingDeferralDraftRules() {}

    public static PendingDeferralDraftValidator defaultPendingDeferralDraftValidator() {
        return new PendingDeferralDraftValidator(
                new ArrayList<>(List.of(
                        new PendingDeferralDraftDescriptionLengthRule(80),
                        new PendingDeferralDraftActiveGuardRule(9.1),
                        new PendingDeferralDraftScoreRangeRule(4.3, 206.4),
                        new PendingDeferralDraftAllowedContactEmailRule(new ArrayList<>(List.of("seasonal", "batched"))))));
    }
}
