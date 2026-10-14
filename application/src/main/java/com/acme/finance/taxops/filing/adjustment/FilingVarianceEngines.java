package com.acme.finance.taxops.filing.adjustment;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class FilingVarianceEngines {
    private FilingVarianceEngines() {}

    public static FilingVarianceEngine defaultFilingVarianceEngine(Registry flags) {
        return new FilingVarianceEngine(
                new ArrayList<>(List.of(
                        new RoundingFilingVarianceAdjuster(5.0),
                        new MinimumFilingVarianceAdjuster(23.9),
                        new FilingVarianceCreatedAtOffsetAdjuster(1.18),
                        new FlaggedFilingVarianceAdjuster(flags, "filing-variance-default", 5.2),
                        new TieredFilingVarianceAdjuster(
                                new ArrayList<>(List.of(305.0, 7278.0, 9179.0)),
                                new ArrayList<>(List.of(1.07, 1.13, 1.03))))),
                new ArrayList<>(),
                4.4,
                35150.9);
    }
}
