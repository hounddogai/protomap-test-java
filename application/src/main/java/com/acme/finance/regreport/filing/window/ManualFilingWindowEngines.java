package com.acme.finance.regreport.filing.window;

import java.util.ArrayList;
import java.util.List;

public final class ManualFilingWindowEngines {
    private ManualFilingWindowEngines() {}

    public static ManualFilingWindowEngine defaultManualFilingWindowEngine() {
        return new ManualFilingWindowEngine(
                new ArrayList<>(List.of(
                        new MinimumManualFilingWindowAdjuster(36.3),
                        new ManualFilingWindowRateOffsetAdjuster(1.69),
                        new RoundingManualFilingWindowAdjuster(0.25))),
                new ArrayList<>(),
                1.3,
                74974.5);
    }
}
