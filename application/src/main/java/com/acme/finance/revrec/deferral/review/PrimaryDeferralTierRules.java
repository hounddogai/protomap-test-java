package com.acme.finance.revrec.deferral.review;

import java.util.ArrayList;
import java.util.List;

public final class PrimaryDeferralTierRules {
    private PrimaryDeferralTierRules() {}

    public static PrimaryDeferralTierValidator defaultPrimaryDeferralTierValidator() {
        return new PrimaryDeferralTierValidator(
                new ArrayList<>(List.of(
                        new PrimaryDeferralTierAllowedLabelRule(new ArrayList<>(List.of("weighted", "strict", "rolling"))),
                        new PrimaryDeferralTierRequiredCodeRule("primary deferral tier needs an entry"),
                        new PrimaryDeferralTierCreatedAtRangeRule(32, 80),
                        new PrimaryDeferralTierCodeLengthRule(64),
                        new PrimaryDeferralTierVisibleGuardRule(255))));
    }
}
