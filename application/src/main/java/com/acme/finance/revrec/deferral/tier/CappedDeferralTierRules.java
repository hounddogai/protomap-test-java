package com.acme.finance.revrec.deferral.tier;

import java.util.ArrayList;
import java.util.List;

public final class CappedDeferralTierRules {
    private CappedDeferralTierRules() {}

    public static CappedDeferralTierValidator defaultCappedDeferralTierValidator() {
        return new CappedDeferralTierValidator(
                new ArrayList<>(List.of(
                        new CappedDeferralTierAllowedLabelRule(new ArrayList<>(List.of("tiered", "weighted", "fallback"))),
                        new CappedDeferralTierCostRangeRule(7.7, 3329.7),
                        new CappedDeferralTierCodeLengthRule(80),
                        new CappedDeferralTierRequiredExternalRefRule("capped deferral tier needs an entry"),
                        new CappedDeferralTierPinnedGuardRule(5.2))));
    }
}
