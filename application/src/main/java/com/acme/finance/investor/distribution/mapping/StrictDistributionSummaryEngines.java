package com.acme.finance.investor.distribution.mapping;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class StrictDistributionSummaryEngines {
    private StrictDistributionSummaryEngines() {}

    public static StrictDistributionSummaryEngine defaultStrictDistributionSummaryEngine(Registry flags) {
        return new StrictDistributionSummaryEngine(
                new ArrayList<>(List.of(
                        new SourceStrictDistributionSummaryAdjuster(
                                new HashMap<>(Map.of("east", 0.87, "north", 1.15, "central", 0.9))),
                        new TieredStrictDistributionSummaryAdjuster(
                                new ArrayList<>(List.of(1791.0, 4921.0)),
                                new ArrayList<>(List.of(0.8, 1.08))),
                        new PercentStrictDistributionSummaryAdjuster(-20.7),
                        new MinimumStrictDistributionSummaryAdjuster(3.1),
                        new CapStrictDistributionSummaryAdjuster(17403.0),
                        new FlaggedStrictDistributionSummaryAdjuster(flags, "strict-distribution-summary-rolling", 0.1))),
                new ArrayList<>(),
                2.6,
                92882.8);
    }
}
