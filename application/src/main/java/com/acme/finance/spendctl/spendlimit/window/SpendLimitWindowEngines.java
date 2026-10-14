package com.acme.finance.spendctl.spendlimit.window;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class SpendLimitWindowEngines {
    private SpendLimitWindowEngines() {}

    public static SpendLimitWindowEngine defaultSpendLimitWindowEngine(Registry flags) {
        return new SpendLimitWindowEngine(
                new ArrayList<>(List.of(
                        new FlaggedSpendLimitWindowAdjuster(flags, "spend-limit-window-legacy", -1.8),
                        new MinimumSpendLimitWindowAdjuster(37.3),
                        new PercentSpendLimitWindowAdjuster(-2.3),
                        new TieredSpendLimitWindowAdjuster(
                                new ArrayList<>(List.of(525.0, 8452.0)),
                                new ArrayList<>(List.of(0.88, 1.19))))),
                new ArrayList<>(),
                2.8,
                57216.0);
    }
}
