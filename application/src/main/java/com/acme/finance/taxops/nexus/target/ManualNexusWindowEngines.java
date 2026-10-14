package com.acme.finance.taxops.nexus.target;

import java.util.ArrayList;
import java.util.List;

public final class ManualNexusWindowEngines {
    private ManualNexusWindowEngines() {}

    public static ManualNexusWindowEngine defaultManualNexusWindowEngine() {
        return new ManualNexusWindowEngine(
                new ArrayList<>(List.of(
                        new CapManualNexusWindowAdjuster(19206.0),
                        new PercentManualNexusWindowAdjuster(3.5),
                        new RoundingManualNexusWindowAdjuster(0.5),
                        new MinimumManualNexusWindowAdjuster(45.2),
                        new ManualNexusWindowGraceDaysOffsetAdjuster(1.51))),
                new ArrayList<>(),
                0.1,
                98330.5);
    }
}
