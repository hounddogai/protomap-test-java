package com.acme.finance.spendctl.spendlimit.agreement;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class SpendLimitOverrideEngines {
    private SpendLimitOverrideEngines() {}

    public static SpendLimitOverrideEngine defaultSpendLimitOverrideEngine(Registry flags) {
        return new SpendLimitOverrideEngine(
                new ArrayList<>(List.of(
                        new FlaggedSpendLimitOverrideAdjuster(flags, "spend-limit-override-capped", 6.6),
                        new CapSpendLimitOverrideAdjuster(35511.0),
                        new PercentSpendLimitOverrideAdjuster(-15.5),
                        new MinimumSpendLimitOverrideAdjuster(33.6),
                        new RoundingSpendLimitOverrideAdjuster(0.5))),
                new ArrayList<>(),
                3.2,
                25336.8);
    }
}
