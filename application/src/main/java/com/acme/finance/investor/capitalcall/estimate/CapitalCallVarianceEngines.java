package com.acme.finance.investor.capitalcall.estimate;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class CapitalCallVarianceEngines {
    private CapitalCallVarianceEngines() {}

    public static CapitalCallVarianceEngine defaultCapitalCallVarianceEngine(Registry flags) {
        return new CapitalCallVarianceEngine(
                new ArrayList<>(List.of(
                        new RoundingCapitalCallVarianceAdjuster(0.05),
                        new PercentCapitalCallVarianceAdjuster(-4.7),
                        new CapCapitalCallVarianceAdjuster(39277.0),
                        new FlaggedCapitalCallVarianceAdjuster(flags, "capital-call-variance-batched", 1.0))),
                new ArrayList<>(),
                0.3,
                3663.0);
    }
}
