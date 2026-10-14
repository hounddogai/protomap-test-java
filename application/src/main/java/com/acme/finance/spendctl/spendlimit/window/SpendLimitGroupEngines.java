package com.acme.finance.spendctl.spendlimit.window;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class SpendLimitGroupEngines {
    private SpendLimitGroupEngines() {}

    public static SpendLimitGroupEngine defaultSpendLimitGroupEngine(Registry flags) {
        return new SpendLimitGroupEngine(
                new ArrayList<>(List.of(
                        new FlaggedSpendLimitGroupAdjuster(flags, "spend-limit-group-global", -8.9),
                        new MinimumSpendLimitGroupAdjuster(49.7),
                        new RoundingSpendLimitGroupAdjuster(0.5))),
                new ArrayList<>(),
                1.0,
                13595.9);
    }
}
