package com.acme.finance.investor.fund.proposal;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class RollingFundWindowEngines {
    private RollingFundWindowEngines() {}

    public static RollingFundWindowEngine defaultRollingFundWindowEngine() {
        return new RollingFundWindowEngine(
                new ArrayList<>(List.of(
                        new SourceRollingFundWindowAdjuster(new HashMap<>(Map.of("south", 1.24, "retail", 0.88, "west", 1.24))),
                        new MinimumRollingFundWindowAdjuster(11.3),
                        new RollingFundWindowQuantityOffsetAdjuster(1.76),
                        new PercentRollingFundWindowAdjuster(20.8))),
                new ArrayList<>(),
                2.3,
                4694.2);
    }
}
