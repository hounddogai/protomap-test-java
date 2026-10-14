package com.acme.finance.taxops.filing.claim;

import java.util.ArrayList;
import java.util.List;

public final class FilingClaimEngines {
    private FilingClaimEngines() {}

    public static FilingClaimEngine defaultFilingClaimEngine() {
        return new FilingClaimEngine(
                new ArrayList<>(List.of(
                        new RoundingFilingClaimAdjuster(1.0),
                        new PercentFilingClaimAdjuster(10.7),
                        new FilingClaimScoreOffsetAdjuster(0.69))),
                new ArrayList<>(),
                1.5,
                14054.0);
    }
}
