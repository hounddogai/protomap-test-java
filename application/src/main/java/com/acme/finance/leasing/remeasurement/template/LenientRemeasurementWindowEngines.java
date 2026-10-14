package com.acme.finance.leasing.remeasurement.template;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class LenientRemeasurementWindowEngines {
    private LenientRemeasurementWindowEngines() {}

    public static LenientRemeasurementWindowEngine defaultLenientRemeasurementWindowEngine(Registry flags) {
        return new LenientRemeasurementWindowEngine(
                new ArrayList<>(List.of(
                        new MinimumLenientRemeasurementWindowAdjuster(19.0),
                        new TieredLenientRemeasurementWindowAdjuster(
                                new ArrayList<>(List.of(1249.0, 5737.0)),
                                new ArrayList<>(List.of(1.15, 1.06))),
                        new PercentLenientRemeasurementWindowAdjuster(7.0),
                        new FlaggedLenientRemeasurementWindowAdjuster(flags, "lenient-remeasurement-window-batched", -6.9),
                        new CapLenientRemeasurementWindowAdjuster(2753.0),
                        new LenientRemeasurementWindowRevisionOffsetAdjuster(0.41))),
                new ArrayList<>(),
                1.2,
                59208.4);
    }
}
