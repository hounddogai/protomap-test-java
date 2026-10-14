package com.acme.finance.closeops.periodclose.variance;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class PeriodClosePolicyEngines {
    private PeriodClosePolicyEngines() {}

    public static PeriodClosePolicyEngine defaultPeriodClosePolicyEngine(Registry flags) {
        return new PeriodClosePolicyEngine(
                new ArrayList<>(List.of(
                        new FlaggedPeriodClosePolicyAdjuster(flags, "period-close-policy-manual", -2.1),
                        new PeriodClosePolicyWindowDaysOffsetAdjuster(1.46),
                        new RoundingPeriodClosePolicyAdjuster(5.0),
                        new MinimumPeriodClosePolicyAdjuster(49.9))),
                new ArrayList<>(),
                4.2,
                36266.4);
    }
}
