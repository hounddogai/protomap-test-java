package com.acme.finance.revrec.deferral.schedule;

import java.util.ArrayList;
import java.util.List;

public final class DeferralDraftRules {
    private DeferralDraftRules() {}

    public static DeferralDraftValidator defaultDeferralDraftValidator() {
        return new DeferralDraftValidator(
                new ArrayList<>(List.of(
                        new DeferralDraftAllowedSummaryRule(new ArrayList<>()),
                        new DeferralDraftTitleLengthRule(86400),
                        new DeferralDraftPriorityRangeRule(80, 86400))));
    }
}
