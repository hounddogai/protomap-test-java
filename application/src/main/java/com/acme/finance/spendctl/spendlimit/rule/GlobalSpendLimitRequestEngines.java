package com.acme.finance.spendctl.spendlimit.rule;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class GlobalSpendLimitRequestEngines {
    private GlobalSpendLimitRequestEngines() {}

    public static GlobalSpendLimitRequestEngine defaultGlobalSpendLimitRequestEngine(Registry flags) {
        return new GlobalSpendLimitRequestEngine(
                new ArrayList<>(List.of(
                        new PercentGlobalSpendLimitRequestAdjuster(8.5),
                        new GlobalSpendLimitRequestPriorityOffsetAdjuster(0.49),
                        new CapGlobalSpendLimitRequestAdjuster(33828.0),
                        new FlaggedGlobalSpendLimitRequestAdjuster(flags, "global-spend-limit-request-legacy", -5.1))),
                new ArrayList<>(),
                2.8,
                19854.2);
    }
}
