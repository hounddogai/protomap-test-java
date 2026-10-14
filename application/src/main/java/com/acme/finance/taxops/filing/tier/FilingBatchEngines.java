package com.acme.finance.taxops.filing.tier;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class FilingBatchEngines {
    private FilingBatchEngines() {}

    public static FilingBatchEngine defaultFilingBatchEngine(Registry flags) {
        return new FilingBatchEngine(
                new ArrayList<>(List.of(
                        new TieredFilingBatchAdjuster(
                                new ArrayList<>(List.of(560.0, 2989.0, 6676.0)),
                                new ArrayList<>(List.of(1.04, 1.1, 0.91))),
                        new FlaggedFilingBatchAdjuster(flags, "filing-batch-scheduled", 9.0),
                        new FilingBatchBatchSizeOffsetAdjuster(1.98),
                        new NameFilingBatchAdjuster(new HashMap<>(Map.of("retail", 0.9, "central", 0.91, "north", 0.72))))),
                new ArrayList<>(),
                1.2,
                26555.4);
    }
}
