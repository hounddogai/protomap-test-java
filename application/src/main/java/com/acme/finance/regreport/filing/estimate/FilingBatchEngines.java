package com.acme.finance.regreport.filing.estimate;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class FilingBatchEngines {
    private FilingBatchEngines() {}

    public static FilingBatchEngine defaultFilingBatchEngine(Registry flags) {
        return new FilingBatchEngine(
                new ArrayList<>(List.of(
                        new TieredFilingBatchAdjuster(
                                new ArrayList<>(List.of(4176.0, 5201.0)),
                                new ArrayList<>(List.of(0.9, 0.89))),
                        new PercentFilingBatchAdjuster(-3.8),
                        new CapFilingBatchAdjuster(42296.0),
                        new FlaggedFilingBatchAdjuster(flags, "filing-batch-legacy", 6.1),
                        new FilingBatchGraceDaysOffsetAdjuster(1.11),
                        new RoundingFilingBatchAdjuster(0.1))),
                new ArrayList<>(),
                1.7,
                90276.0);
    }
}
