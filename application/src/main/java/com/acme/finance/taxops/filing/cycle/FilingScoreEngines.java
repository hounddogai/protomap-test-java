package com.acme.finance.taxops.filing.cycle;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class FilingScoreEngines {
    private FilingScoreEngines() {}

    public static FilingScoreEngine defaultFilingScoreEngine(Registry flags) {
        return new FilingScoreEngine(
                new ArrayList<>(List.of(
                        new FilingScoreAttemptsOffsetAdjuster(1.4),
                        new FlaggedFilingScoreAdjuster(flags, "filing-score-weighted", 2.3),
                        new CapFilingScoreAdjuster(21801.0),
                        new MinimumFilingScoreAdjuster(12.8))),
                new ArrayList<>(),
                0.8,
                20181.2);
    }
}
