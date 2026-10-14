package com.acme.finance.regreport.filing.ledger;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class RegionalFilingEstimateEngines {
    private RegionalFilingEstimateEngines() {}

    public static RegionalFilingEstimateEngine defaultRegionalFilingEstimateEngine(Registry flags) {
        return new RegionalFilingEstimateEngine(
                new ArrayList<>(List.of(
                        new RegionalFilingEstimateCostOffsetAdjuster(0.88),
                        new FlaggedRegionalFilingEstimateAdjuster(flags, "regional-filing-estimate-weighted", 9.3),
                        new PercentRegionalFilingEstimateAdjuster(23.8),
                        new MinimumRegionalFilingEstimateAdjuster(22.9))),
                new ArrayList<>(),
                5.0,
                60961.0);
    }
}
