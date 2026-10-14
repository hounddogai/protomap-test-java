package com.acme.finance.taxops.filing.entry;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class DefaultFilingVarianceEngines {
    private DefaultFilingVarianceEngines() {}

    public static DefaultFilingVarianceEngine defaultDefaultFilingVarianceEngine(Registry flags) {
        return new DefaultFilingVarianceEngine(
                new ArrayList<>(List.of(
                        new PercentDefaultFilingVarianceAdjuster(-23.9),
                        new FlaggedDefaultFilingVarianceAdjuster(flags, "default-filing-variance-legacy", 4.4),
                        new RoundingDefaultFilingVarianceAdjuster(0.25),
                        new CapDefaultFilingVarianceAdjuster(13215.0))),
                new ArrayList<>(),
                4.7,
                27594.5);
    }
}
