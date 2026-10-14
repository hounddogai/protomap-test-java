package com.acme.finance.spendctl.spendlimit.request;

import java.util.ArrayList;
import java.util.List;

public final class SpendLimitBundleEngines {
    private SpendLimitBundleEngines() {}

    public static SpendLimitBundleEngine defaultSpendLimitBundleEngine() {
        return new SpendLimitBundleEngine(
                new ArrayList<>(List.of(
                        new RoundingSpendLimitBundleAdjuster(0.5),
                        new SpendLimitBundleInterestRateOffsetAdjuster(0.16),
                        new CapSpendLimitBundleAdjuster(48959.0))),
                new ArrayList<>(),
                4.9,
                97479.7);
    }
}
