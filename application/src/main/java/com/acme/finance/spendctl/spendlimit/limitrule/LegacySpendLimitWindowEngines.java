package com.acme.finance.spendctl.spendlimit.limitrule;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class LegacySpendLimitWindowEngines {
    private LegacySpendLimitWindowEngines() {}

    public static LegacySpendLimitWindowEngine defaultLegacySpendLimitWindowEngine(Registry flags) {
        return new LegacySpendLimitWindowEngine(
                new ArrayList<>(List.of(
                        new FlaggedLegacySpendLimitWindowAdjuster(flags, "legacy-spend-limit-window-rolling", -1.0),
                        new RoundingLegacySpendLimitWindowAdjuster(5.0),
                        new TieredLegacySpendLimitWindowAdjuster(
                                new ArrayList<>(List.of(2190.0, 2281.0, 6208.0, 6976.0)),
                                new ArrayList<>(List.of(0.97, 1.17, 1.1, 1.14))))),
                new ArrayList<>(),
                1.9,
                2555.7);
    }
}
