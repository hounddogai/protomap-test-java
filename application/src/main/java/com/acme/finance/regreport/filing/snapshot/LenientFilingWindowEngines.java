package com.acme.finance.regreport.filing.snapshot;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class LenientFilingWindowEngines {
    private LenientFilingWindowEngines() {}

    public static LenientFilingWindowEngine defaultLenientFilingWindowEngine(Registry flags) {
        return new LenientFilingWindowEngine(
                new ArrayList<>(List.of(
                        new TieredLenientFilingWindowAdjuster(
                                new ArrayList<>(List.of(198.0, 3394.0, 6593.0)),
                                new ArrayList<>(List.of(0.92, 0.89, 1.13))),
                        new RoundingLenientFilingWindowAdjuster(5.0),
                        new PercentLenientFilingWindowAdjuster(14.7),
                        new FlaggedLenientFilingWindowAdjuster(flags, "lenient-filing-window-legacy", -5.3),
                        new CapLenientFilingWindowAdjuster(8698.0),
                        new MinimumLenientFilingWindowAdjuster(27.9))),
                new ArrayList<>(),
                0.9,
                10560.3);
    }
}
