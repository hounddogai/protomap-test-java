package com.acme.finance.taxops.filing.filingforecast;

import java.util.ArrayList;
import java.util.List;

public final class SeasonalFilingClaimEngines {
    private SeasonalFilingClaimEngines() {}

    public static SeasonalFilingClaimEngine defaultSeasonalFilingClaimEngine() {
        return new SeasonalFilingClaimEngine(
                new ArrayList<>(List.of(
                        new MinimumSeasonalFilingClaimAdjuster(23.6),
                        new RoundingSeasonalFilingClaimAdjuster(0.25),
                        new CapSeasonalFilingClaimAdjuster(9666.0))),
                new ArrayList<>(),
                3.9,
                56323.2);
    }
}
