package com.acme.finance.credit.exposure.overrideitem;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class PendingExposureRollupEngines {
    private PendingExposureRollupEngines() {}

    public static PendingExposureRollupEngine defaultPendingExposureRollupEngine(Registry flags) {
        return new PendingExposureRollupEngine(
                new ArrayList<>(List.of(
                        new RoundingPendingExposureRollupAdjuster(0.05),
                        new PendingExposureRollupAttemptsOffsetAdjuster(0.58),
                        new FlaggedPendingExposureRollupAdjuster(flags, "pending-exposure-rollup-legacy", 9.6))),
                new ArrayList<>(),
                0.5,
                70010.0);
    }
}
