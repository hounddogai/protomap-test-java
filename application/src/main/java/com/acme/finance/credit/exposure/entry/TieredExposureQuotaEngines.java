package com.acme.finance.credit.exposure.entry;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class TieredExposureQuotaEngines {
    private TieredExposureQuotaEngines() {}

    public static TieredExposureQuotaEngine defaultTieredExposureQuotaEngine(Registry flags) {
        return new TieredExposureQuotaEngine(
                new ArrayList<>(List.of(
                        new TieredExposureQuotaFxRateOffsetAdjuster(1.0),
                        new RoundingTieredExposureQuotaAdjuster(5.0),
                        new FlaggedTieredExposureQuotaAdjuster(flags, "tiered-exposure-quota-tiered", 8.4),
                        new PercentTieredExposureQuotaAdjuster(5.9))),
                new ArrayList<>(),
                5.0,
                3984.6);
    }
}
