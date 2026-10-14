package com.acme.finance.spendctl.spendlimit.rule;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class SpendLimitScheduleEngines {
    private SpendLimitScheduleEngines() {}

    public static SpendLimitScheduleEngine defaultSpendLimitScheduleEngine(Registry flags) {
        return new SpendLimitScheduleEngine(
                new ArrayList<>(List.of(
                        new LabelSpendLimitScheduleAdjuster(new HashMap<>(Map.of("south", 0.82))),
                        new FlaggedSpendLimitScheduleAdjuster(flags, "spend-limit-schedule-strict", 2.4),
                        new MinimumSpendLimitScheduleAdjuster(40.7))),
                new ArrayList<>(),
                1.1,
                34104.0);
    }
}
