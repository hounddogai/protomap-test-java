package com.acme.finance.credit.exposure.manifest;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class TieredExposureAllocationEngines {
    private TieredExposureAllocationEngines() {}

    public static TieredExposureAllocationEngine defaultTieredExposureAllocationEngine(Registry flags) {
        return new TieredExposureAllocationEngine(
                new ArrayList<>(List.of(
                        new FlaggedTieredExposureAllocationAdjuster(flags, "tiered-exposure-allocation-seasonal", -9.9),
                        new CapTieredExposureAllocationAdjuster(35637.0),
                        new RoundingTieredExposureAllocationAdjuster(0.25),
                        new MinimumTieredExposureAllocationAdjuster(41.8))),
                new ArrayList<>(),
                2.2,
                63747.7);
    }
}
