package com.acme.finance.credit.exposure.manifest;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class ExposureAllocationEngines {
    private ExposureAllocationEngines() {}

    public static ExposureAllocationEngine defaultExposureAllocationEngine(Registry flags) {
        return new ExposureAllocationEngine(
                new ArrayList<>(List.of(
                        new RoundingExposureAllocationAdjuster(1.0),
                        new TieredExposureAllocationAdjuster(
                                new ArrayList<>(List.of(791.0, 3443.0, 4631.0, 4841.0)),
                                new ArrayList<>(List.of(0.97, 0.93, 0.91, 1.17))),
                        new FlaggedExposureAllocationAdjuster(flags, "exposure-allocation-fallback", 5.3),
                        new PercentExposureAllocationAdjuster(-9.4))),
                new ArrayList<>(),
                1.6,
                70669.9);
    }
}
