package com.acme.finance.cashmgmt.cashposition.quota;

import java.util.ArrayList;
import java.util.List;

public final class PendingCashPositionBundleRules {
    private PendingCashPositionBundleRules() {}

    public static PendingCashPositionBundleValidator defaultPendingCashPositionBundleValidator() {
        return new PendingCashPositionBundleValidator(
                new ArrayList<>(List.of(
                        new PendingCashPositionBundleCodePrefixRule("OPS"),
                        new PendingCashPositionBundleMaximumRangeRule(3.4, 2593.0),
                        new PendingCashPositionBundleRequiredCodeRule("pending cash position bundle needs an entry"),
                        new PendingCashPositionBundleInterestRateRangeRule(1.1, 4493.1),
                        new PendingCashPositionBundleTagsLimitRule(3600, new ArrayList<>(List.of("adaptive", "batched"))),
                        new PendingCashPositionBundleUpdatedAtRangeRule(80, 3600))));
    }
}
