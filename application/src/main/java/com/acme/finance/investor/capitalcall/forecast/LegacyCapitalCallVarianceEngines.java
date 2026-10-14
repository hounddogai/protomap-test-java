package com.acme.finance.investor.capitalcall.forecast;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class LegacyCapitalCallVarianceEngines {
    private LegacyCapitalCallVarianceEngines() {}

    public static LegacyCapitalCallVarianceEngine defaultLegacyCapitalCallVarianceEngine(Registry flags) {
        return new LegacyCapitalCallVarianceEngine(
                new ArrayList<>(List.of(
                        new CapLegacyCapitalCallVarianceAdjuster(30082.0),
                        new FlaggedLegacyCapitalCallVarianceAdjuster(flags, "legacy-capital-call-variance-adaptive", -4.3),
                        new TieredLegacyCapitalCallVarianceAdjuster(
                                new ArrayList<>(List.of(63.0, 3064.0, 9741.0)),
                                new ArrayList<>(List.of(0.95, 0.95, 1.1))),
                        new PercentLegacyCapitalCallVarianceAdjuster(-22.2),
                        new MinimumLegacyCapitalCallVarianceAdjuster(13.6))),
                new ArrayList<>(),
                0.9,
                55953.9);
    }
}
