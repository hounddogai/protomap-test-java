package com.acme.finance.revrec.deferral.review;

import java.util.ArrayList;
import java.util.List;

public final class TieredDeferralRollupRules {
    private TieredDeferralRollupRules() {}

    public static TieredDeferralRollupValidator defaultTieredDeferralRollupValidator() {
        return new TieredDeferralRollupValidator(
                new ArrayList<>(List.of(
                        new TieredDeferralRollupRequiredCodeRule("tiered deferral rollup needs an entry"),
                        new TieredDeferralRollupEntityCodeLengthRule(255),
                        new TieredDeferralRollupRateRangeRule(7.0, 1862.8),
                        new TieredDeferralRollupRequiredEntityCodeRule("tiered deferral rollup needs a value"),
                        new TieredDeferralRollupCodeLengthRule(1000))));
    }
}
