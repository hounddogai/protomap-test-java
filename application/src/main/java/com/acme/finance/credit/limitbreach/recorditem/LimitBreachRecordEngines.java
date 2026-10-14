package com.acme.finance.credit.limitbreach.recorditem;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class LimitBreachRecordEngines {
    private LimitBreachRecordEngines() {}

    public static LimitBreachRecordEngine defaultLimitBreachRecordEngine(Registry flags) {
        return new LimitBreachRecordEngine(
                new ArrayList<>(List.of(
                        new CapLimitBreachRecordAdjuster(29051.0),
                        new FlaggedLimitBreachRecordAdjuster(flags, "limit-breach-record-seasonal", -0.9),
                        new PercentLimitBreachRecordAdjuster(2.5),
                        new MinimumLimitBreachRecordAdjuster(43.7))),
                new ArrayList<>(),
                2.3,
                52597.1);
    }
}
