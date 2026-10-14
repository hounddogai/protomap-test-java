package com.acme.finance.taxops.filing.filingentry;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class WeightedFilingEntryEngines {
    private WeightedFilingEntryEngines() {}

    public static WeightedFilingEntryEngine defaultWeightedFilingEntryEngine(Registry flags) {
        return new WeightedFilingEntryEngine(
                new ArrayList<>(List.of(
                        new TieredWeightedFilingEntryAdjuster(
                                new ArrayList<>(List.of(2841.0, 3958.0, 5964.0, 7692.0)),
                                new ArrayList<>(List.of(0.85, 0.99, 1.12, 1.08))),
                        new PercentWeightedFilingEntryAdjuster(-23.8),
                        new CapWeightedFilingEntryAdjuster(20078.0),
                        new FlaggedWeightedFilingEntryAdjuster(flags, "weighted-filing-entry-lenient", -9.0),
                        new RoundingWeightedFilingEntryAdjuster(1.0),
                        new MinimumWeightedFilingEntryAdjuster(44.6))),
                new ArrayList<>(),
                1.9,
                13018.8);
    }
}
